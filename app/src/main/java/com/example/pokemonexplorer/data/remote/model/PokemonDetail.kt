package com.example.pokemonexplorer.data.remote.model

import com.google.gson.annotations.SerializedName

data class PokemonDetail(
    val id: Int,
    val name: String,
    val height: Int,
    val weight: Int,
    val sprites: PokemonSprites,
    val types: List<PokemonType>,
    val abilities: List<PokemonAbility>
)

data class PokemonSprites(
    @SerializedName("front_default")
    val frontDefault: String?
)

data class PokemonType(
    val slot: Int,
    val type: PokemonSummary
)

data class PokemonAbility(
    val ability: PokemonSummary,

    @SerializedName("is_hidden")
    val isHidden: Boolean,

    val slot: Int
)

