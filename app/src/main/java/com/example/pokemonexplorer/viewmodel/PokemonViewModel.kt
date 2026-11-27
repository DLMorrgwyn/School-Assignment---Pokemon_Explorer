package com.example.pokemonexplorer.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pokemonexplorer.data.repository.PokemonRepository
import com.example.pokemonexplorer.data.remote.model.PokemonSummary
import com.example.pokemonexplorer.data.remote.model.PokemonDetail
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch



class PokemonViewModel(
    private val repository: PokemonRepository) : ViewModel() {

    private val _pokemonList = MutableStateFlow<List<PokemonSummary>>(emptyList())
    val pokemonList: StateFlow<List<PokemonSummary>> = _pokemonList.asStateFlow()

    private val _pokemonDetail = MutableStateFlow<PokemonDetail?>(null)
    val pokemonDetail: StateFlow<PokemonDetail?> = _pokemonDetail.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _errorMessage = MutableStateFlow<String?>(null)
    val errorMessage: StateFlow<String?> = _errorMessage.asStateFlow()
    companion object {
        private const val TAG = "PokemonExplorer"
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
}


