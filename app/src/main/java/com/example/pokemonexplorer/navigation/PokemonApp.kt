package com.example.pokemonexplorer.navigation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.pokemonexplorer.ui.components.PokemonCard
import com.example.pokemonexplorer.ui.components.PokemonNavigation
import com.example.pokemonexplorer.ui.screens.DetailsScreen
import com.example.pokemonexplorer.ui.screens.ExploreScreen
import com.example.pokemonexplorer.ui.screens.FavoritesScreen
import com.example.pokemonexplorer.viewmodel.PokemonViewModel


@Composable
fun PokemonApp(viewModel: PokemonViewModel) {

    //EXPLORE STATE
    val explorePokemon by viewModel.filteredExplorePokemon
        .collectAsStateWithLifecycle()

    val exploreSearchQuery by viewModel.exploreSearchQuery
        .collectAsStateWithLifecycle()

    val exploreTypes by viewModel.exploreTypes
        .collectAsStateWithLifecycle()

    val exploreAbilities by viewModel.exploreAbilities
        .collectAsStateWithLifecycle()

    val exploreSelectedType by viewModel.exploreSelectedType
        .collectAsStateWithLifecycle()

    val exploreSelectedAbility by viewModel.exploreSelectedAbility
        .collectAsStateWithLifecycle()
    //FAVORITES STATE
    val favorites by viewModel.filteredFavorites
        .collectAsStateWithLifecycle()

    val favoritesSearchQuery by viewModel.favoritesSearchQuery
        .collectAsStateWithLifecycle()

    val favoritesTypes by viewModel.favoriteTypes
        .collectAsStateWithLifecycle()

    val favoritesAbility by viewModel.favoritesAbilities
        .collectAsStateWithLifecycle()

    val favoritesSelectedType by viewModel.favoritesSelectedType
        .collectAsStateWithLifecycle()

    val favoritesSelectedAbility by viewModel.favoritesSelectedAbility
        .collectAsStateWithLifecycle()
    //SHARED STATE
    val favoriteIDs by viewModel.favoriteIDs
        .collectAsStateWithLifecycle()

    val pokemonDetail by viewModel.pokemonDetail
        .collectAsStateWithLifecycle()

    val savedPokemonDetail by viewModel.savedPokemonDetail
        .collectAsStateWithLifecycle()

    val abilityDescriptions by viewModel.abilityDescriptions
        .collectAsStateWithLifecycle()

    val isLoading by viewModel.isLoading
        .collectAsStateWithLifecycle()

    val errorMessage by viewModel.errorMessage
        .collectAsStateWithLifecycle()
    //NAVIGATION STATE
    var selectedScreen by rememberSaveable {
        mutableStateOf("explore")
    }
    var previousScreen by rememberSaveable {
        mutableStateOf("explore")
    }
    LaunchedEffect(Unit) {
        viewModel.loadExplorePokemon()
    }
    LaunchedEffect(savedPokemonDetail, pokemonDetail) {
        val abilities = savedPokemonDetail?.abilities
            ?.map { it.abilityName }
            ?: pokemonDetail?.abilities
                ?.map { it.ability.name }
            ?: emptyList()
        viewModel.loadAbilityDescriptions(abilities )
    }

    Scaffold(
        bottomBar = {
            if (selectedScreen != "detail") {
                PokemonNavigation(
                    selectedScreen = selectedScreen,
                    onScreenSelected = { screen ->
                        selectedScreen = screen
                    }
                )
            }
        }
    ) { innerPadding ->

        Box(
            modifier = Modifier.padding(innerPadding)
        ) {
            //EXPLORE
            when (selectedScreen) {
                "explore" -> {
                    ExploreScreen(
                        pokemon = explorePokemon,
                        searchQuery = exploreSearchQuery,
                        types = exploreTypes,
                        abilities = exploreAbilities,
                        selectedType = exploreSelectedType,
                        selectedAbility = exploreSelectedAbility,
                        isLoading = isLoading,
                        errorMessage = errorMessage,
                        onSearchChange = viewModel::updateExploreSearch,
                        onTypeSelected = viewModel::selectExploreType,
                        onAbilitySelected = viewModel::selectExploreAbility
                    ) { pokemon ->

                        PokemonCard(
                            pokemonID = pokemon.id,
                            name = pokemon.name,
                            imageSource = pokemon.sprites.frontDefault,
                            types = pokemon.types.map { it.type.name },
                            selectedAbility = exploreSelectedAbility,
                            isFavorite = pokemon.id in favoriteIDs,
                            onFavoriteClick = {
                                viewModel.toggleFavorite(pokemon)
                            },
                            onCardClick = {
                                previousScreen = selectedScreen
                                viewModel.loadPokemonDetail(pokemon.id)
                                selectedScreen = "detail"
                            }
                        )
                    }
                }
                //FAVORITES
                "favorites" -> {
                    FavoritesScreen(
                        pokemon = favorites,
                        searchQuery = favoritesSearchQuery,
                        types = favoritesTypes,
                        abilities = favoritesAbility,
                        selectedType = favoritesSelectedType,
                        selectedAbility = favoritesSelectedAbility,
                        onSearchChange = viewModel::updateFavoritesSearch,
                        onTypeSelected = viewModel::selectFavoritesType,
                        onAbilitySelected = viewModel::selectFavoritesAbility
                    ) { detail ->

                        PokemonCard(
                            pokemonID = detail.pokemon.id,
                            name = detail.pokemon.name,
                            detail.images.firstOrNull {
                                it.imageType == "front_default"
                            }?.let {
                                viewModel.getImageSource(it)
                            } ,
                            types = detail.types.map { it.typeName },
                            selectedAbility = favoritesSelectedAbility,
                            isFavorite = detail.pokemon.id in favoriteIDs,
                            onFavoriteClick = {
                                viewModel.deletePokemon(detail.pokemon.id)
                            },
                            onCardClick = {
                                previousScreen = selectedScreen
                                viewModel.loadPokemonDetail(detail.pokemon.id)
                                selectedScreen = "detail"
                            }
                        )
                    }
                }
                //DETAIL
                "detail" -> {
                    val local = savedPokemonDetail
                    val remote = pokemonDetail

                    when {
                        isLoading -> {
                            Box(
                                modifier = Modifier.fillMaxSize(),
                                contentAlignment = Alignment.Center
                            ) {
                                CircularProgressIndicator()
                            }
                        }
                        //LOCAL DATA
                        local != null -> {
                            DetailsScreen(
                                pokemonID = local.pokemon.id,
                                name = local.pokemon.name,
                                images = local.images.filter { it.imageType == "front_default" }
                                .map { viewModel.getImageSource(it) },
                                types = local.types.map { it.typeName },
                                abilities = local.abilities.map { it.abilityName },
                                abilityDescriptions = abilityDescriptions,
                                height = local.pokemon.height,
                                weight = local.pokemon.weight,
                                isFavorite = local.pokemon.id in favoriteIDs,
                                onFavoriteClick = {
                                    if (local.pokemon.id in favoriteIDs) {
                                        viewModel.deletePokemon(local.pokemon.id)
                                    } else {
                                        viewModel.saveLocalFavorite(local)
                                    }
                                },
                                onBackClick = {
                                    selectedScreen = previousScreen
                                }
                            )
                        }
                        //REMOTE DATA
                        remote != null -> {
                            DetailsScreen(
                                pokemonID = remote.id,
                                name = remote.name,
                                images = listOfNotNull(remote.sprites.frontDefault),
                                types = remote.types.map { it.type.name },
                                abilities = remote.abilities.map { it.ability.name },
                                abilityDescriptions = abilityDescriptions,
                                height = remote.height,
                                weight = remote.weight,
                                isFavorite = remote.id in favoriteIDs,
                                onFavoriteClick = {
                                    viewModel.toggleFavorite(remote)
                                },
                                onBackClick = {
                                    selectedScreen = previousScreen
                                }
                            )
                        }

                        else -> {
                            Box(
                                modifier = Modifier.fillMaxSize(),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = errorMessage ?: "No details available",
                                    color = MaterialTheme.colorScheme.error
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}






