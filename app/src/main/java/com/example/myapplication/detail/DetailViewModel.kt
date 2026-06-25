package com.example.myapplication.detail

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.navigation.toRoute
import com.example.myapplication.search.SearchUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class DetailViewModel(savedStateHandle: SavedStateHandle): ViewModel() {
    private val route: DetailRoute = savedStateHandle.toRoute<DetailRoute>()

    private val _uiState = MutableStateFlow(DetailUiState(route.name, route.abilities))
    val uiState: StateFlow<DetailUiState> = _uiState.asStateFlow()
}