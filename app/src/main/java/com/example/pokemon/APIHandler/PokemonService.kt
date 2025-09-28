package com.example.pokemon

import retrofit2.Call
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query
import retrofit2.http.Url

interface PokemonService {

    // Fetch a list of Pokémon (for listing purposes)
    @GET("pokemon")
    fun getPokemonList(@Query("limit") limit: Int = 50): Call<PokemonResponse>

    @GET
    fun getPokemonDetailsByUrl(@Url url: String): Call<PokemonDetailResponse>
}
