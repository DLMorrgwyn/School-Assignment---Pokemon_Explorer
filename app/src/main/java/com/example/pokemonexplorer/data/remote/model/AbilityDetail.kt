package com.example.pokemonexplorer.data.remote.model

import com.google.gson.annotations.SerializedName

data class AbilityDetail(
    val id: Int,
    val name: String,
    @SerializedName("effect_entries")
    val effectEntries: List<AbilityEffect>,
    val pokemon: List<AbilityPokemon>
)

data class AbilityEffect(
    val effect: String,
    @SerializedName("short_effect")
    val shortEffect: String,
    val language: PokemonSummary
)

data class AbilityPokemon(
    @SerializedName("is_hidden")
    val isHidden: Boolean,
    val slot: Int,
    val pokemon: PokemonSummary
)

