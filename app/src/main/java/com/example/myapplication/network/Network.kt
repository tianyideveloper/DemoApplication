package com.example.myapplication.network

import com.example.myapplication.data.PokemonSpeciesGraphQLRequest
import com.example.myapplication.data.PokemonSpeciesGraphQlResponse
import kotlinx.serialization.json.Json
import okhttp3.MediaType
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory
import retrofit2.http.Body
import retrofit2.http.POST

val networkJson = Json { ignoreUnknownKeys = true }

val retrofit = Retrofit.Builder()
    .baseUrl("https://graphql.pokeapi.co/")
    .addConverterFactory(networkJson.asConverterFactory(MediaType.get("application/json; charset=utf-8")))
    .build()

val pokemonService = retrofit.create(PokemonService::class.java)

interface PokemonService{
    @POST("v1beta2")
    suspend fun searchPokemonSpecies(@Body request: PokemonSpeciesGraphQLRequest): PokemonSpeciesGraphQlResponse
}