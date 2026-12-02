package com.example.pokemonexplorer.data.remote.model

import com.google.gson.annotations.SerializedName

data class AbilityDetail(
    val id: Int,
    val name: String,

    @SerializedName("effect_entries")
    val effectEntries: List<AbilityEffect>
)

data class AbilityEffect(
    val effect: String,

    @SerializedName("short_effect")
    val shortEffect: String,
    val language: PokemonSummary
)
