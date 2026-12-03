package com.example.pokemonexplorer.viewmodel

import android.util.Log
import java.net.UnknownHostException
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pokemonexplorer.data.local.entity.PokemonImageEntity
import com.example.pokemonexplorer.data.repository.PokemonRepository
import com.example.pokemonexplorer.data.remote.model.PokemonSummary
import com.example.pokemonexplorer.data.remote.model.PokemonDetail as RemoteDetail
import com.example.pokemonexplorer.data.local.model.PokemonDetail as LocalDetail
import com.example.pokemonexplorer.data.mapper.toLocalDetail
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.Job


class PokemonViewModel(

    private val repository: PokemonRepository) : ViewModel() {

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _errorMessage = MutableStateFlow<String?>(null)
    val errorMessage: StateFlow<String?> = _errorMessage.asStateFlow()

    private val _pokemonDetail = MutableStateFlow<RemoteDetail?>(null)
    val pokemonDetail: StateFlow<RemoteDetail?> = _pokemonDetail.asStateFlow()

    private val _savedPokemonDetail = MutableStateFlow<LocalDetail?>(null)
    val savedPokemonDetail = _savedPokemonDetail.asStateFlow()

    private val _pokemonList = MutableStateFlow<List<PokemonSummary>>(emptyList())
    val pokemonList: StateFlow<List<PokemonSummary>> = _pokemonList.asStateFlow()

    private val _explorePokemon = MutableStateFlow<List<RemoteDetail>>(emptyList())
    val explorePokemon = _explorePokemon.asStateFlow()

    private var originalExplorePokemon = MutableStateFlow<List<RemoteDetail>>(emptyList())

    private var abilitySearchJob: Job? = null

    private val _abilityDescriptions = MutableStateFlow<Map<String, String>>(emptyMap())
    val abilityDescriptions = _abilityDescriptions.asStateFlow()

    val exploreTypes = originalExplorePokemon.map { pokemon ->
        pokemon.flatMap { detail ->
            detail.types.map { it.type.name }
        }.distinct().sorted()
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )


    val exploreAbilities = originalExplorePokemon.map { pokemon ->
        pokemon.flatMap { detail ->
            detail.abilities.map { it.ability.name }
        }.distinct().sorted()
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    // EXPLORE SEARCH AND FILTER STATE
    private val _exploreSearchQuery = MutableStateFlow("")
    val exploreSearchQuery = _exploreSearchQuery.asStateFlow()

    private val _exploreSelectedType = MutableStateFlow<String?>(null)
    val exploreSelectedType = _exploreSelectedType.asStateFlow()

    private val _exploreSelectedAbility = MutableStateFlow<String?>(null)
    val exploreSelectedAbility = _exploreSelectedAbility.asStateFlow()

    val filteredExplorePokemon = combine(
        explorePokemon,
        exploreSearchQuery,
        exploreSelectedType,
        exploreSelectedAbility
    ) { pokemon, query, type, ability ->
        pokemon.filter { detail ->

            val matchesSearch =
                query.isBlank() || detail.name.contains(
                    query, ignoreCase = true
                ) ||
                        detail.id.toString() == query.trim()

            val matchesType =
                type == null || detail.types.any { it.type.name == type }

            val matchesAbility =
                ability == null ||
                        detail.abilities.any { it.ability.name == ability }

            matchesSearch && matchesType && matchesAbility
        }.sortedWith(
            compareBy<RemoteDetail> {
                it.types.minByOrNull { type -> type.slot }
                    ?.type?.name.orEmpty()
            }.thenBy {
                it.name
            }
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )
    val favorites: StateFlow<List<LocalDetail>> =
        repository.getFavorites()
            .catch { error ->
                _errorMessage.value = error.message
                Log.e(TAG, "Unable to retrieve favorites", error)
            }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5000),
                initialValue = emptyList()
            )
    val favoriteIDs: StateFlow<Set<Int>> = favorites.map { pokemon ->
        pokemon.map { it.pokemon.id }.toSet()
    }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptySet()
        )

    val favoriteTypes = favorites.map { pokemon ->
        pokemon.flatMap { detail ->
            detail.types.map { it.typeName }
        }.distinct().sorted()
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    val favoritesAbilities = favorites
        .map { pokemon ->
            pokemon.flatMap { detail ->
                detail.abilities.map { it.abilityName }
            }.distinct().sorted()
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    //FAVORITES SEARCH AND FILTER STATE
    private val _favoritesSearchQuery = MutableStateFlow("")
    val favoritesSearchQuery = _favoritesSearchQuery.asStateFlow()
    private val _favoritesSelectedType = MutableStateFlow<String?>(null)
    val favoritesSelectedType = _favoritesSelectedType.asStateFlow()
    private val _favoritesSelectedAbility = MutableStateFlow<String?>(null)
    val favoritesSelectedAbility = _favoritesSelectedAbility.asStateFlow()

    val filteredFavorites = combine(
        favorites,
        favoritesSearchQuery,
        favoritesSelectedType,
        favoritesSelectedAbility
    ) { pokemon, query, type, ability ->
        pokemon.filter { detail ->

            val matchesSearch =
                query.isBlank() ||
                        detail.pokemon.name.contains(query, ignoreCase = true) ||
                        detail.pokemon.id.toString() == query.trim()

            val matchesType =
                type == null ||
                        detail.types.any { it.typeName == type }

            val matchesAbility =
                ability == null ||
                        detail.abilities.any { it.abilityName == ability }

            matchesSearch && matchesType && matchesAbility
        }.sortedWith(
            compareBy<LocalDetail> {
                it.types.minByOrNull { type -> type.slot }
                    ?.typeName.orEmpty()
            }.thenBy {
                it.pokemon.name
            }
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    companion object {
        private const val TAG = "PokemonExplorer"
    }
    //-------------STATE MANAGEMENT-------------

    fun updateExploreSearch(query: String) {
        _exploreSearchQuery.value = query
    }

    fun selectExploreType(type: String?) {
        _exploreSelectedType.value = type
    }

    fun selectExploreAbility(ability: String?) {
        abilitySearchJob?.cancel()

        _exploreSelectedAbility.value = ability

        abilitySearchJob = viewModelScope.launch {

            _isLoading.value = true
            _errorMessage.value = null

            try {
                if (ability == null) {
                    _explorePokemon.value =
                        originalExplorePokemon.value
                } else {
                    repository.getPokemonByAbility(ability)
                        .onSuccess { pokemon ->
                            _explorePokemon.value = pokemon
                        }
                        .onFailure { error ->
                            _errorMessage.value = when (error) {
                                is java.net.UnknownHostException ->
                                    "Unable to connect. You can still access your saved Pokémon in Favourites."

                                else -> error.message
                                    ?: "Unable to load Pokémon."
                            }
                        }
                }
            } finally {
                _isLoading.value = false
            }
        }
    }


    fun updateFavoritesSearch(query: String) {
        _favoritesSearchQuery.value = query
    }

    fun selectFavoritesType(type: String?) {
        _favoritesSelectedType.value = type
    }

    fun selectFavoritesAbility(ability: String?) {
        _favoritesSelectedAbility.value = ability
    }

    fun loadAbilityDescriptions(abilities: List<String>) {
        viewModelScope.launch {
            abilities.distinct().forEach { abilityName ->

                if (abilityName !in _abilityDescriptions.value) {
                    repository.getAbilityEffect(abilityName)
                        .onSuccess { description ->
                            if (description != null) {
                                _abilityDescriptions.update {
                                    it + (abilityName to description)
                                }
                            }
                        }
                }
            }
        }
    }

    fun toggleFavorite(pokemon: RemoteDetail) {
        viewModelScope.launch {
            repository.pokemonExists(pokemon.id)
                .onSuccess { exists ->
                    if (exists) {
                        repository.deletePokemon(pokemon.id)
                            .onFailure { error ->
                                _errorMessage.value = error.message
                                Log.e(TAG, "Unable to delete favorite", error)
                            }
                    } else {
                        repository.savePokemon(pokemon.toLocalDetail())
                            .onFailure { error ->
                                _errorMessage.value = error.message
                                Log.e(TAG, "Unable to save favorite", error)
                            }
                    }
                }
                .onFailure { error ->
                    _errorMessage.value = error.message
                    Log.e(TAG, "Unable to check favorite", error)
                }
        }
    }

    fun retrieveSavedPokemon() {
        viewModelScope.launch {
            val records = repository.getFavorites().first()
            Log.d(TAG, "Total saved Pokémon: ${records.size}")
            records.forEach { detail ->
                Log.d(TAG, "Saved Pokémon: $detail")
            }
        }
    }

    fun getPokemonList(limit: Int = 20, offset: Int = 0) {
        viewModelScope.launch {
            _isLoading.value = true
            _errorMessage.value = null

            Log.d(TAG, "GET pokemon?limit=$limit&offset=$offset")

            repository.getPokemonList(limit, offset)
                .onSuccess { response ->
                    _pokemonList.value = response.results
                    Log.d(TAG, "API request successful")
                    Log.d(TAG, "Pokémon: ${response.results}")
                }
                .onFailure { error ->
                    _errorMessage.value = error.message
                    Log.e(TAG, "API request failed", error)
                }

            _isLoading.value = false
        }
    }

    fun loadExplorePokemon(
        limit: Int = 20,
        offset: Int = 0
    ) {
        viewModelScope.launch {
            _isLoading.value = true
            _errorMessage.value = null

            try {
                repository.getPokemonDetails(limit, offset)
                    .onSuccess { pokemon ->
                        originalExplorePokemon.value = pokemon
                        _explorePokemon.value = pokemon
                    }
                    .onFailure { error ->
                        _errorMessage.value = when (error) {
                            is UnknownHostException ->
                                "Unable to connect. You can still access your saved Pokémon in Favourites."

                            else -> error.message ?: "Unable to load Pokémon."
                        }
                    }
            } finally {
                _isLoading.value = false
            }
        }
    }


    fun getPokemonDetail(id: Int) {
        viewModelScope.launch {
            _isLoading.value = true
            _errorMessage.value = null

            Log.d(TAG, "GET pokemon/$id")

            repository.getPokemonDetail(id)
                .onSuccess { pokemon ->
                    _pokemonDetail.value = pokemon
                    Log.d(TAG, "API request successful")
                    Log.d(TAG, "Pokémon: $pokemon")
                }
                .onFailure { error ->
                    _errorMessage.value = error.message
                    Log.e(TAG, "API request failed", error)
                }
            _isLoading.value = false
        }
    }

    fun loadPokemonDetail(pokemonID: Int) {
        viewModelScope.launch {
            _isLoading.value = true
            _errorMessage.value = null
            _pokemonDetail.value = null
            _savedPokemonDetail.value = null

            try {
                val savedPokemon = repository
                    .getSavedPokemon(pokemonID)
                    .getOrThrow()

                if (savedPokemon != null) {
                    _savedPokemonDetail.value = savedPokemon
                } else {
                    _pokemonDetail.value = repository
                        .getPokemonDetail(pokemonID)
                        .getOrThrow()
                }
            } catch (error: CancellationException) {
                _errorMessage.value =
                    error.message ?: "Unable to retrieve Pokémon."
                Log.e(TAG, "Unable to retrieve details.", error)
            } finally {
                _isLoading.value = false
            }
        }
    }
    fun getImageSource(image: PokemonImageEntity): String {
        return repository.getImageSource(image)
    }
    fun saveLocalFavorite(pokemon: LocalDetail) {
        viewModelScope.launch {
            repository.savePokemon(pokemon)
                .onFailure { error ->
                    _errorMessage.value = error.message
                    Log.e(TAG, "Unable to save favorite", error)
                }
        }
    }

    fun deletePokemon(pokemonID: Int) {
        viewModelScope.launch {
            repository.deletePokemon(pokemonID)
                .onSuccess { rowsDeleted ->
                    Log.d(TAG, "Pokémon records deleted: $rowsDeleted")
                }
                .onFailure { error ->
                    _errorMessage.value = error.message
                    Log.e(TAG, "Unable to delete Pokémon", error)
                }
        }
    }
}


