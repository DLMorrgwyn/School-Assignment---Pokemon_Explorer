package com.example.pokemonexplorer.data.local.entity

import androidx.room.Entity
import androidx.room.ForeignKey

@Entity(
    tableName = "pokemon_images",

    primaryKeys = ["pokemonID", "imageType"],

    foreignKeys = [
        ForeignKey(
            entity = PokemonEntity::class,
            parentColumns = ["id"],
            childColumns =  ["pokemonID"],
            onDelete = ForeignKey.CASCADE
        )
    ]
)

data class PokemonImageEntity(
    val pokemonID: Int,
    val imageType: String,
    val imageUrl: String
)
