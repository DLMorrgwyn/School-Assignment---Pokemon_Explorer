package com.example.pokemonexplorer.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "ability_description")
data class AbilityDescriptionEntity(
    @PrimaryKey
    val abilityName: String,
    val abilityDescription: String?
)