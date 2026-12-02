package com.example.pokemonexplorer.data.local.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index

@Entity(
    tableName = "pokemon_types",

    primaryKeys = ["pokemonID", "typeName"],

    foreignKeys = [
        ForeignKey(
            entity = PokemonEntity::class,
            parentColumns = ["id"],
            ["pokemonID"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [
        Index(value = ["typeName"])
    ]
)

data class PokemonTypeEntity(
    val pokemonID: Int,
    val typeName: String,
    val slot: Int
)