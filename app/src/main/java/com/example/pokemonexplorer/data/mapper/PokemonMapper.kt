package com.example.pokemonexplorer.data.mapper

import com.example.pokemonexplorer.data.remote.model.PokemonDetail as RemoteDetail
import com.example.pokemonexplorer.data.local.model.PokemonDetail as LocalDetail
import com.example.pokemonexplorer.data.local.entity.PokemonEntity
import com.example.pokemonexplorer.data.local.entity.PokemonTypeEntity
import com.example.pokemonexplorer.data.local.entity.PokemonAbilityEntity
import com.example.pokemonexplorer.data.local.entity.PokemonImageEntity



fun RemoteDetail.toLocalDetail(): LocalDetail {
    return  LocalDetail(
        pokemon = PokemonEntity(
        id = id,
        name = name,
        height = height,
        weight = weight
        ),
        types = types.map { item ->
            PokemonTypeEntity(
                pokemonID = id,
                typeName = item.type.name,
                slot = item.slot
            )
        },

        abilities = abilities.map { item ->
            PokemonAbilityEntity(
                pokemonID = id,
                abilityName = item.ability.name,
                isHidden = item.isHidden,
                slot = item.slot
            )
        },

        images = listOfNotNull(
        sprites.frontDefault?.let { url ->
            PokemonImageEntity(
                pokemonID = id,
                imageType = "front_default",
                imageUrl = url
            )
          }
        )

    )
}


