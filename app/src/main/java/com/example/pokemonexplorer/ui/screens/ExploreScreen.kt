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
fun <T> ExploreScreen(
    pokemon: List<T>,
    searchQuery: String,
    types: List<String>,
    abilities: List<String>,
    selectedType: String?,
    selectedAbility: String?,
    isLoading: Boolean,
    errorMessage: String?,
    onSearchChange: (String) -> Unit,
    onTypeSelected: (String?) -> Unit,
    onAbilitySelected: (String?) -> Unit,
    modifier: Modifier = Modifier,
    pokemonCard: @Composable (T) -> Unit
) {
    var showFilters by remember { mutableStateOf(false) }

    Column (
        modifier = modifier
            .fillMaxSize()
            .background(AppBackground)
    ) {
        Text(
            text = "Explore Pokémon",
            style = MaterialTheme.typography.headlineSmall,
            modifier = Modifier.padding(12 .dp)
        )

        PokemonSearchBar(
            searchQuery =  searchQuery,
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
            when {
                isLoading -> {
                    CircularProgressIndicator()
                }

                errorMessage != null -> {
                    Text(
                        text = errorMessage,
                        color = MaterialTheme.colorScheme.error
                    )
                }

                pokemon.isEmpty() -> {
                    Text("No Pokémon found")
                }

                else -> {
                    PokemonGrid(
                        pokemon = pokemon,
                        modifier = Modifier.fillMaxSize(),
                        pokemonCard = pokemonCard
                    )
                }
            }
        }
    }

}

