package com.example.myapplication.search

import kotlinx.serialization.Serializable

@Serializable
data class SearchUiState(
    val isLoading: Boolean = false,
    val searchResult: List<PokemonSpecieUiState>? = null
)

@Serializable
data class PokemonSpecieUiState(
    val name: String,
    val captureRate: String,
    val pokemonColor: Int,
    val pokemons: List<PokemonUiState>? = null
)

@Serializable
data class PokemonUiState(
    val id: Int,
    val name: String,
    val abilities: List<String>? = null
)