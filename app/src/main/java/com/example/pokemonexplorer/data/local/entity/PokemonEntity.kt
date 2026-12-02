package com.example.pokemonexplorer.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

//Parent Entity
@Entity(tableName = "pokemon")
data class PokemonEntity(
    @PrimaryKey
    val id: Int,
    val name: String,
    val height: Int,
    val weight: Int
)
