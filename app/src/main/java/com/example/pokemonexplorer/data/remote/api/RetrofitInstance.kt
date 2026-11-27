package com.example.pokemonexplorer.data.remote.api

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import com.example.pokemonexplorer.data.remote.api.PokemonApiService

//Singleton object
object RetrofitInstance {
    private const val BASE_URL = "https://pokeapi.co/api/v2/"

    val api: PokemonApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create()
            )
            .build()
            .create(PokemonApiService::class.java)

    }
}