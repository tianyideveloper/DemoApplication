package com.example.myapplication.search

import androidx.compose.ui.graphics.Color
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.data.PokemonSpeciesGraphQLRequest
import com.example.myapplication.data.generateFuzzyRequest
import com.example.myapplication.network.pokemonService
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import androidx.core.graphics.toColorInt
import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import androidx.paging.cachedIn
import androidx.paging.map
import com.example.myapplication.data.PAGE_SIZE
import com.example.myapplication.data.PokemonSpecie
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.filterNot
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.withContext
import kotlin.collections.map

class SearchViewModel: ViewModel() {
//    private val _uiState = MutableStateFlow(SearchUiState())
//    val uiState: StateFlow<SearchUiState> = _uiState.asStateFlow()

    private val _searchKey = MutableStateFlow("")
    val searchKey: StateFlow<String> = _searchKey.asStateFlow()


    val pagerFlow = _searchKey.debounce(500).flatMapLatest { searchKey->
        if (searchKey.isEmpty() || searchKey.isBlank()){
            flowOf(PagingData.empty())
        } else {

            Pager(
                config = PagingConfig(pageSize = PAGE_SIZE, prefetchDistance = 3, enablePlaceholders = false),
                pagingSourceFactory = { PKMPagingSource(searchKey)}
            ).flow.map { pagingData->
                pagingData.map {
                    entityTransformToUiItem(it)
                }
            }
        }

    }.cachedIn(viewModelScope)

//    val pagerFlow: Flow<PagingData<PokemonSpecieUiState>> = Pager(
//        config = PagingConfig(pageSize = PAGE_SIZE, prefetchDistance = 3, enablePlaceholders = false),
//        pagingSourceFactory = { PKMPagingSource()}
//    ).flow.map { pagingData->
//        pagingData.map {
//            entityTransformToUiItem(it)
//        }
//    }.cachedIn(viewModelScope)
//
//    init {
//        viewModelScope.launch {
//            _searchKey.debounce(500).collectLatest {
//                search(it)
//            }
//        }
//    }


//    suspend fun search(it: String) {
//        if (it.isEmpty()) {
//            _uiState.value = SearchUiState(isLoading = false)
//            return
//        }
//        _uiState.value = SearchUiState(isLoading = true)
//        withContext(Dispatchers.IO) {
//            val response = pokemonService.searchPokemonSpecies(generateFuzzyRequest(it))
//
//            val uiList = response.data?.pokemonSpecies?.map {
//                entityTransformToUiItem(it)
//            }
//
//            _uiState.value = SearchUiState(isLoading = false, uiList)
//        }
//    }

    private fun entityTransformToUiItem(it: PokemonSpecie):  PokemonSpecieUiState{
        val parseColor = try {
            it.pokemonColor?.name?.lowercase()?.toColorInt() ?: "red".toColorInt()
        } catch (e: Exception) {
            "red".toColorInt()
        }
        val pokemonList = it.pokemons?.map {
            val abilities = it.pokemonAbilities?.map { it.ability?.name }?.filterNotNull()
            PokemonUiState(id = it.id, it.name, abilities)
        }
        return PokemonSpecieUiState(it.name, it.captureRate.toString(), parseColor, pokemonList)
    }

    fun updateSearchKey(it: String) {
        _searchKey.value = it
    }
}