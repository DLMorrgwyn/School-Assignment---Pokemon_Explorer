package com.example.pokemonexplorer.data.repository

import com.example.pokemonexplorer.data.remote.api.RetrofitInstance
import com.example.pokemonexplorer.data.local.entity.AbilityDescriptionEntity
import com.example.pokemonexplorer.data.remote.model.PokemonDetail as RemoteDetail
import com.example.pokemonexplorer.data.remote.model.PokemonListResponse
import com.example.pokemonexplorer.data.local.dao.PokemonDAO
import com.example.pokemonexplorer.data.local.model.PokemonDetail as LocalDetail
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.Flow
import android.content.Context
import com.example.pokemonexplorer.data.local.entity.PokemonImageEntity
import java.io.File
import java.net.URL
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext


class PokemonRepository(
    private  val dao: PokemonDAO, context: Context
) {
    private val api = RetrofitInstance.api

    private val imageDirectory = File(
        context.applicationContext.filesDir,"pokemon_images"
    ).apply {
        mkdirs()
    }

    //REMOTE DATA
    suspend fun getPokemonByAbility(
        abilityName: String
    ): Result<List<RemoteDetail>> = safeDataCall {
        api.getAbilityDetail(abilityName)
            .pokemon
            .map { it.pokemon.url}
            .distinct()
            .map {
                url ->
                val id = url.trimEnd('/')
                    .substringAfterLast('/')
                    .toInt()
                api.getPokemonDetail(id)
            }
    }
    suspend fun getPokemonList(
        limit: Int = 20,
        offset: Int = 0
    ): Result<PokemonListResponse> {
        return safeDataCall {
            api.getPokemonList(limit, offset)
        }
    }
    private suspend fun saveImage(
        image: PokemonImageEntity
    ) = withContext(Dispatchers.IO) {
        val file = File(imageDirectory, "${image.pokemonID}_${image.imageType}.png")
        if (!file.exists()) {
            val tempFile = File(imageDirectory, "${file.name}.tmp")
            try {val connection = URL(image.imageUrl).openConnection()
                connection.connectTimeout = 10000
                connection.readTimeout = 10000

                connection.getInputStream().use { input ->
                    tempFile.outputStream().use { output ->
                        input.copyTo(output)
                    }
                }

                check(tempFile.renameTo(file))
            } finally {
                tempFile.delete()
            }
        }
    }

    fun getImageSource(image: PokemonImageEntity): String {
        val file = File(imageDirectory, "${image.pokemonID}_${image.imageType}.png")
        return if (file.exists()) {
            file.absolutePath
        } else {
            image.imageUrl
        }
    }
    suspend fun getPokemonDetail(
        id: Int
    ): Result<RemoteDetail> {
        return safeDataCall {
            api.getPokemonDetail(id)
        }
    }
//GET ABILITY EFFECTS DESCRIPTION
    suspend fun getAbilityEffect(
        abilityName: String
    ): Result<String?> = safeDataCall {  //error handling

        val savedDescription = dao.getAbilityDescription(abilityName)

        if(savedDescription != null) {
            savedDescription
        } else {
            val ability = api.getAbilityDetail(abilityName)

            val description = ability.effectEntries
                .firstOrNull { it.language.name == "en" }  //first English entry
                ?.shortEffect              //short description
            if(description != null) {
                dao.insertAbilityDescription(
                    AbilityDescriptionEntity(
                        abilityName = abilityName,
                        abilityDescription = description
                    )
                )
            }
            description
        }
    }
    //LOCAL DATA
    fun getFavorites(): Flow<List<LocalDetail>> {
        return dao.getAllPokemon()
    }
    suspend fun getPokemonDetails(
        limit: Int = 20,
        offset: Int = 0
    ): Result<List<RemoteDetail>> = safeDataCall {

        val response = getPokemonList(limit, offset).getOrThrow()
            //get results and put into summary list
           //remove forward slashes and convert ID to integer
        response.results.map { summary ->
            val pokemonID = summary.url
                .trimEnd('/')
                .substringAfterLast('/')
                .toInt()

            getPokemonDetail(pokemonID).getOrThrow()
        }
    }
    suspend fun savePokemon(
        pokemon: LocalDetail
    ): Result<Unit> {
        return safeDataCall {
            dao.insertPokemonDetail(pokemon)
            pokemon.abilities.forEach { ability ->
                getAbilityEffect(ability.abilityName)
            }
            pokemon.images.forEach { image ->

                safeDataCall {
                    saveImage(image)
                }
            }
        }
    }

    suspend fun getSavedPokemon(
        pokemonID: Int
    ): Result<LocalDetail?> {
        return safeDataCall {
            dao.getPokemonDetail(pokemonID)
        }
    }

    suspend fun deletePokemon(
        pokemonID: Int): Result<Int> {
        return safeDataCall {
            dao.deletePokemon(pokemonID)
        }
    }
    suspend fun pokemonExists(
        pokemonID: Int
    ): Result<Boolean> {
        return safeDataCall {
            dao.pokemonExists(pokemonID)
        }
    }
    private suspend fun <T> safeDataCall(
        request: suspend () -> T
    ): Result<T> {
        return try {
            Result.success(request())
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}

