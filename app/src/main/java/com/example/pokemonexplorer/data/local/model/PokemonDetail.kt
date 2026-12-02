package com.example.pokemonexplorer.data.local.model

import androidx.room.Embedded
import androidx.room.Relation
import com.example.pokemonexplorer.data.local.entity.PokemonEntity
import com.example.pokemonexplorer.data.local.entity.PokemonTypeEntity
import com.example.pokemonexplorer.data.local.entity.PokemonAbilityEntity
import com.example.pokemonexplorer.data.local.entity.PokemonImageEntity



data class PokemonDetail(

    //Parent
    @Embedded
    val pokemon: PokemonEntity,

    //Child
    @Relation(parentColumn = "id", entityColumn = "pokemonID")
    var types: List<PokemonTypeEntity>,

    //Child
    @Relation(parentColumn = "id", entityColumn = "pokemonID")
    val abilities: List<PokemonAbilityEntity>,

    //Child
    @Relation(parentColumn = "id", entityColumn = "pokemonID")
    val images: List<PokemonImageEntity>
)
