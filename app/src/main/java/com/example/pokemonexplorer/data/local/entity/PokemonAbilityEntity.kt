package com.example.pokemonexplorer.data.local.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index

@Entity(
    tableName = "pokemon_abilities",

    primaryKeys = ["pokemonID", "abilityName"],

    foreignKeys = [
        ForeignKey(
            entity = PokemonEntity::class,
            parentColumns = ["id"],
            childColumns = ["pokemonID"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [
        Index(value = ["abilityName"])
    ]
)

data class PokemonAbilityEntity(
    val pokemonID: Int,
    val abilityName: String,
    val isHidden: Boolean,
    val slot: Int
)
