package com.example.pokemonexplorer.data.remote.api

import com.example.pokemonexplorer.data.remote.model.AbilityDetail
import com.example.pokemonexplorer.data.remote.model.PokemonDetail
import com.example.pokemonexplorer.data.remote.model.PokemonListResponse
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface PokemonApiService {
    @GET("pokemon")
    suspend fun getPokemonList(
        @Query("limit") limit: Int = 20,
        @Query("offset") offset: Int = 0
    ): PokemonListResponse

    @GET("pokemon/{id}")
    suspend fun getPokemonDetail(
        @Path("id") id: Int
    ): PokemonDetail

    @GET("ability/{name}")
    suspend fun getAbilityDetail(
        @Path("name") name: String
    ): AbilityDetail
}

