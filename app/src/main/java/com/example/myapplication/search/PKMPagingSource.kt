package com.example.myapplication.search

import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.example.myapplication.data.PokemonSpecie
import com.example.myapplication.data.PokemonSpeciesGraphQLRequest
import com.example.myapplication.data.PokemonSpeciesGraphQlResponse
import com.example.myapplication.data.PokemonSpeciesQueryString
import com.example.myapplication.data.PokemonSpeciesQueryStringPaging
import com.example.myapplication.data.generateFuzzyRequest
import com.example.myapplication.network.pokemonService

class PKMPagingSource(private val searchKey: String): PagingSource<Int, PokemonSpecie>() {
    override fun getRefreshKey(state: PagingState<Int, PokemonSpecie>): Int? {
        return null
    }

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, PokemonSpecie> {
        return try {
            val currentPage = params.key ?: 1
            val offset = currentPage*10
            val request = PokemonSpeciesGraphQLRequest(PokemonSpeciesQueryStringPaging, mapOf("keyword" to "%${searchKey}%", "offset" to offset.toString()))

            val response = pokemonService.searchPokemonSpecies(request)
            val list = response.data?.pokemonSpecies ?: emptyList()
            LoadResult.Page(
                data = list,
                prevKey = null,
                nextKey = if (list.size < 10) null else currentPage + 1
            )
        } catch (e: Exception) {
            LoadResult.Error(e)
        }
    }

}