package com.example.pokemonexplorer.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import com.example.pokemonexplorer.data.local.entity.PokemonEntity
import com.example.pokemonexplorer.data.local.entity.PokemonTypeEntity
import com.example.pokemonexplorer.data.local.entity.PokemonAbilityEntity
import com.example.pokemonexplorer.data.local.entity.PokemonImageEntity
import com.example.pokemonexplorer.data.local.model.PokemonDetail
import com.example.pokemonexplorer.data.local.entity.AbilityDescriptionEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface PokemonDAO {

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertPokemon(pokemon: PokemonEntity)

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertTypes(types: List<PokemonTypeEntity>)

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertAbilities(abilities: List<PokemonAbilityEntity>)

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertImages(images: List<PokemonImageEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAbilityDescription(abilityDescription: AbilityDescriptionEntity)

    @Query("SELECT abilityDescription FROM ability_description WHERE abilityName = :abilityName")
    suspend fun getAbilityDescription(abilityName: String): String?
    @Transaction
    suspend fun   insertPokemonDetail(detail: PokemonDetail){
        insertPokemon(detail.pokemon)
        insertTypes(detail.types)
        insertAbilities(detail.abilities)
        insertImages(detail.images)
    }
    @Transaction
    @Query("SELECT * FROM pokemon ORDER BY name")
    fun getAllPokemon() : Flow<List<PokemonDetail>>

   @Transaction
    @Query("SELECT * FROM pokemon WHERE id = :pokemonID")
    suspend fun getPokemonDetail(pokemonID: Int) : PokemonDetail?

    @Query("DELETE FROM pokemon WHERE id = :pokemonID")
    suspend fun deletePokemon(pokemonID: Int): Int

    @Query("SELECT EXISTS(SELECT 1 FROM pokemon WHERE id = :pokemonID)")
    suspend fun pokemonExists(pokemonID: Int): Boolean
}