package com.example.pokeappcompose.api

import com.example.pokeappcompose.data.PokemonResponse
import retrofit2.http.GET

interface PokeApiService {
    @GET("pokemon?limit=20")
    suspend fun getPokemonList(): PokemonResponse
}