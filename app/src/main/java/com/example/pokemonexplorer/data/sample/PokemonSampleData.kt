package com.example.pokemonexplorer.data.sample

import com.example.pokemonexplorer.data.local.entity.PokemonEntity
import com.example.pokemonexplorer.data.local.entity.PokemonTypeEntity
import com.example.pokemonexplorer.data.local.entity.PokemonAbilityEntity
import com.example.pokemonexplorer.data.local.entity.PokemonImageEntity
import com.example.pokemonexplorer.data.local.model.PokemonDetail

object PokemonSampleData {

    private const val IMAGE_URL =
        "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon"

    val bulbasaur = PokemonDetail(
        pokemon = PokemonEntity(1, "bulbasaur", 7, 69),

        types = listOf(
            PokemonTypeEntity(1, "grass", 1),
            PokemonTypeEntity(1, "poison", 2)
        ),
        abilities = listOf(
            PokemonAbilityEntity(1, "overgrow", false, 1),
            PokemonAbilityEntity(1, "chlorophyll", true, 3)
        ),
        images = listOf(
            PokemonImageEntity(1, "front_default", "$IMAGE_URL/1.png"),
            PokemonImageEntity(1, "back_default", "$IMAGE_URL/back/1.png")
        )
    )

    val charmander = PokemonDetail(
        pokemon = PokemonEntity(4, "charmander", 6, 85),

        types = listOf(
            PokemonTypeEntity(4, "fire", 1)
        ),

        abilities = listOf(
            PokemonAbilityEntity(4, "blaze", false, 1),
            PokemonAbilityEntity(4, "solar-power", true, 3)
        ),

        images = listOf(
            PokemonImageEntity(4, "front_default", "$IMAGE_URL/4.png"),
            PokemonImageEntity(4, "back_default", "$IMAGE_URL/back/4.png")
        )
    )

    val squirtle = PokemonDetail(
        pokemon = PokemonEntity(7, "squirtle", 5, 90),

        types = listOf(
            PokemonTypeEntity(7, "water", 1)
        ),

        abilities = listOf(
            PokemonAbilityEntity(7, "torrent", false, 1),
            PokemonAbilityEntity(7, "rain-dish", true, 3)
        ),

        images = listOf(
            PokemonImageEntity(7, "front_default", "$IMAGE_URL/7.png"),
            PokemonImageEntity(7, "back_default", "$IMAGE_URL/back/7.png")
        )
    )

    val samplePokemon = listOf(
        bulbasaur, charmander, squirtle
    )
}