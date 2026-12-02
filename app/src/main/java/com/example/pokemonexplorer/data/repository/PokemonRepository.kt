package com.example.pokemonexplorer.data.repository

import com.example.pokemonexplorer.data.remote.api.RetrofitInstance
import com.example.pokemonexplorer.data.remote.model.PokemonDetail as RemoteDetail
import com.example.pokemonexplorer.data.remote.model.PokemonListResponse
import com.example.pokemonexplorer.data.local.dao.PokemonDAO
import com.example.pokemonexplorer.data.local.model.PokemonDetail as LocalDetail
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.Flow



class PokemonRepository(
    private  val dao: PokemonDAO
) {
    private val api = RetrofitInstance.api

    //Remote Data
    suspend fun getPokemonList(
        limit: Int = 20,
        offset: Int = 0
    ): Result<PokemonListResponse> {
        return safeDataCall {
            api.getPokemonList(limit, offset)
        }
    }
    suspend fun getPokemonDetail(
        id: Int
    ): Result<RemoteDetail> {
        return safeDataCall {
            api.getPokemonDetail(id)
        }
    }

    suspend fun getAbilityEffect(
        abilityName: String
    ): Result<String?> = safeDataCall {  //error handling
        val ability = api.getAbilityDetail(abilityName)
        ability.effectEntries.firstOrNull {
            it.language.name == "en" }  //first English entry
            ?.shortEffect              //short description
    }
    //Local Data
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

