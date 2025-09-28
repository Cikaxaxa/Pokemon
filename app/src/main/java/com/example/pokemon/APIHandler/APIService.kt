package com.example.pokemon.Api

import android.util.Log
import com.example.pokemon.AbilitySlot
import com.example.pokemon.PokemonDetailResponse
import com.example.pokemon.PokemonList
import com.example.pokemon.PokemonResponse
import com.example.pokemon.PokemonService
import com.example.pokemon.Sprites
import com.example.pokemon.StatSlot
import com.example.pokemon.TypeSlot
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object ApiHandler {

    // Generic function to handle API calls
    fun <T> makeApiCall(call: Call<T>, onResult: (T?) -> Unit) {
        call.enqueue(object : Callback<T> {
            override fun onResponse(call: Call<T>, response: Response<T>) {
                if (response.isSuccessful) {
                    onResult(response.body())
                } else {
                    Log.e("API Error", "Error: ${response.code()} - ${response.message()}")
                    onResult(null)
                }
            }

            override fun onFailure(call: Call<T>, t: Throwable) {
                Log.e("API Failure", "Error: ${t.message}")
                onResult(null)
            }
        })
    }

    // Fetch Pokémon list using a custom base URL
    fun fetchPokemonList(
        baseUrl: String,
        onResult: (List<PokemonList>?) -> Unit
    ) {
        Log.d("ApiDebug", "Fetching Pokémon list from: $baseUrl")

        val retrofit = Retrofit.Builder()
            .baseUrl(baseUrl)
            .addConverterFactory(GsonConverterFactory.create())
            .build()

        val service = retrofit.create(PokemonService::class.java)
        val call = service.getPokemonList(limit = 50)

        makeApiCall(call) { response ->
            if (response == null) {
                Log.e("ApiDebug", "API response is null")
                onResult(null)
                return@makeApiCall
            }

            val list = (response as? PokemonResponse)?.results?.map { result ->
                val id = result.url.trimEnd('/').split("/").last()
                val pokemon = PokemonList(
                    result.name.replaceFirstChar { it.uppercase() },
                    "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/$id.png",
                    result.url
                )
                Log.d("ApiDebug", "Fetched Pokémon: ${pokemon.name} (ID: $id)")
                pokemon
            }

            Log.d("ApiDebug", "Total Pokémon fetched: ${list?.size ?: 0}")
            onResult(list)
        }
    }

    fun fetchPokemonDetails(
        baseUrl: String,
        onResult: (PokemonDetailResponse?) -> Unit
    ) {
        Log.d("ApiDebug", "Fetching Pokémon list from: $baseUrl")

        val retrofit = Retrofit.Builder()
            .baseUrl(baseUrl)
            .addConverterFactory(GsonConverterFactory.create())
            .build()

        val service = retrofit.create(PokemonService::class.java)
        val call = service.getPokemonDetailsByUrl(baseUrl)

        makeApiCall(call) { response ->
            if (response == null) {
                Log.e("ApiDebug", "API response is null")
                onResult(null)
                return@makeApiCall
            }

            val detail = response as? PokemonDetailResponse

            if (detail != null) {
                val imageUrl = baseUrl
                val id = detail.id ?: 0
                val name = detail.name ?: "Unknown"
                val weight = detail.weight ?: 0
                val height = detail.height ?: 0
                val sprites = detail.sprites ?: Sprites(null)
                val types = detail.types ?: emptyList()
                val abilities = detail.abilities ?: emptyList()
                val stats = detail.stats ?: emptyList()




                Log.d("ApiDebug", "Fetched Pokémon: $name (ID: $id, Image: $imageUrl)")

                // Wrap into your own model if you want
                val pokemon = PokemonDetailResponse(
                    imageUrl = baseUrl,
                    id = id,
                    name = name,
                    weight = weight,
                    height = height,
                    sprites = sprites,
                    types = types,
                    abilities = abilities,
                    stats = stats,
                )

                onResult(pokemon) // if your function expects a list
            } else {
                onResult(null)
            }
        }
    }


}
