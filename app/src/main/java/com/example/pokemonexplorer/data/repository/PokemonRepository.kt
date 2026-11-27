package com.example.pokemonexplorer.data.repository

import com.example.pokemonexplorer.data.remote.api.RetrofitInstance
import com.example.pokemonexplorer.data.remote.model.PokemonDetail
import com.example.pokemonexplorer.data.remote.model.PokemonListResponse
import kotlinx.coroutines.CancellationException



class PokemonRepository {

    private val api = RetrofitInstance.api

    suspend fun getPokemonList(
        limit: Int = 20,
        offset: Int = 0
    ): Result<PokemonListResponse> {
        return safeApiCall {
            api.getPokemonList(limit, offset)
        }
    }

    suspend fun getPokemonDetail(
        id: Int
    ): Result<PokemonDetail> {
        return safeApiCall {
            api.getPokemonDetail(id)
        }
    }

    //Centralized API error handling
    private suspend fun <T> safeApiCall(
        request: suspend () -> T
    ): Result<T> {
        return try {
            Result.success(request())
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
