package com.example.myapplication.search

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Close
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Divider
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.paging.LoadState
import androidx.paging.compose.collectAsLazyPagingItems
import com.example.myapplication.data.PokemonSpecie
import kotlinx.coroutines.delay

@Composable
fun SearchScreen(
    viewModel: SearchViewModel = viewModel(),
    onPokemonClick: (PokemonUiState)-> Unit
){

//    val uiState by viewModel.uiState.collectAsState()
    val lazyPagingItems = viewModel.pagerFlow.collectAsLazyPagingItems()
    val searchKey by viewModel.searchKey.collectAsState()
//    var searchKey by remember { mutableStateOf("") }

//    LaunchedEffect(searchKey) {
//        delay(500)
//        viewModel.search(searchKey)
//    }

    Column(modifier = Modifier
        .fillMaxSize()
        .safeContentPadding()
        .padding(horizontal = 24.dp, vertical = 8.dp)) {

        OutlinedTextField(
            value = searchKey,
            onValueChange = { viewModel.updateSearchKey(it) },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            trailingIcon = {
                if (searchKey.isNotEmpty()) {
                    IconButton(onClick = { viewModel.updateSearchKey("") }) {
                        Icon(Icons.Outlined.Close, contentDescription = "Clear")
                    }
                }
            },
            shape = RoundedCornerShape(12.dp),
            textStyle = LocalTextStyle.current.copy(fontSize = 20.sp)
        )

        if (searchKey.isNotEmpty() && lazyPagingItems.loadState.refresh == LoadState.Loading) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        } else if (lazyPagingItems.loadState.refresh is LoadState.NotLoading && lazyPagingItems.itemCount == 0) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text("empty")
            }
        } else {
            LazyColumn(Modifier.fillMaxSize()) {
                items(count = lazyPagingItems.itemCount) { index ->
                    val item = lazyPagingItems.get(index)
                    item?.let {
                        PokemonSpecieItem(it, onPokemonClick)
                        HorizontalDivider()
                    }
                }
                when (lazyPagingItems.loadState.append) {
                    is LoadState.Loading -> {
                        item { CircularProgressIndicator() }
                    }

                    is LoadState.Error -> {
                        item { Text("Failed", color = Color.Red) }
                    }

                    else -> {}
                }
            }
        }





//        if (uiState.isLoading) {
//            Box(
//                modifier = Modifier.fillMaxSize(),
//                contentAlignment = Alignment.Center
//            ) {
//                CircularProgressIndicator()
//            }
//        } else {
//            val result = uiState.searchResult
//            if (result?.isNotEmpty() == true) {
//                LazyColumn(
//                    Modifier
//                        .fillMaxSize()
//                        .weight(1f)
//                ) {
//                    items(result) { item ->
//                        PokemonSpecieItem(item, onPokemonClick)
//                        HorizontalDivider()
//                    }
//
//                }
//            } else {
//                Box(
//                    modifier = Modifier.fillMaxSize(),
//                    contentAlignment = Alignment.Center
//                ) {
//                    Text("Empty", style = MaterialTheme.typography.bodyLarge)
//                }
//            }
//        }

    }
}

@Composable
fun PokemonSpecieItem(item: PokemonSpecieUiState, onPokemonClick: (PokemonUiState)-> Unit) {
    Column(Modifier
        .fillMaxWidth()
        .wrapContentHeight()
        .padding(horizontal = 16.dp, vertical = 12.dp)) {
        Row(Modifier
            .fillMaxWidth()
            .wrapContentHeight()) {
            Text("color: ")
            Spacer(Modifier
                .size(24.dp)
                .background(Color(item.pokemonColor)))
        }
        Text("species name: ${item.name}")
        Text("capture rate: ${item.captureRate}")

        if (item.pokemons?.isNotEmpty() == true) {
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .wrapContentHeight()
                    .padding(start = 16.dp),
                shape = RoundedCornerShape(8.dp),
                color = MaterialTheme.colorScheme.surfaceVariant
            ){
                Column(Modifier
                    .fillMaxWidth()
                    .wrapContentHeight()
                    .padding(horizontal = 8.dp, vertical = 8.dp)) {
                    item.pokemons.forEach {
                        Text(text = "pokemon: ${it.name}", modifier = Modifier.clickable(true, onClick = {onPokemonClick(it)}))
                    }
                }
            }
        }
    }
}