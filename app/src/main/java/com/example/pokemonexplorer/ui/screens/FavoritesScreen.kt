package com.example.pokemonexplorer.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.background
import com.example.pokemonexplorer.ui.theme.AppBackground
import com.example.pokemonexplorer.ui.components.*

@Composable
fun <T> FavoritesScreen(
    pokemon: List<T>,
    searchQuery: String,
    types: List<String>,
    abilities: List<String>,
    selectedType: String?,
    selectedAbility: String?,
    onSearchChange: (String) -> Unit,
    onTypeSelected: (String?) -> Unit,
    onAbilitySelected: (String?) -> Unit,
    modifier: Modifier = Modifier,
    pokemonCard: @Composable (T) -> Unit
) {
    var showFilters by remember { mutableStateOf(false) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(AppBackground)
    ) {
        Text(
            text = "Favourite Pokémon",
            style = MaterialTheme.typography.headlineSmall,
            modifier = Modifier.padding(12.dp)
        )

        PokemonSearchBar(
            searchQuery = searchQuery,
            onSearchChange = onSearchChange,
            onFilterClick = {
                showFilters = !showFilters
            }
        )

        if (showFilters) {
            PokemonFilters(
                types = types,
                abilities = abilities,
                selectedType = selectedType,
                selectedAbility = selectedAbility,
                onTypeSelected = onTypeSelected,
                onAbilitySelected = onAbilitySelected
            )
        }

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            contentAlignment = Alignment.Center
        ) {
            if (pokemon.isEmpty()) {
                Text(
                    text = if (
                        searchQuery.isNotBlank() ||
                        selectedType != null ||
                        selectedAbility != null
                    ) {
                        "No matching Pokémon found"
                    } else {
                        "No favourite Pokémon saved"
                    }
                )
            } else {
                PokemonGrid(
                    pokemon = pokemon,
                    modifier = Modifier.fillMaxSize(),
                    pokemonCard = pokemonCard
                )
            }
        }
    }
}
