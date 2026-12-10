package com.example.dogbreedsgallery.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.dogbreedsgallery.di.AppDependencies
import com.example.dogbreedsgallery.ui.common.BreedViewModelFactory
import com.example.dogbreedsgallery.ui.viewmodel.BreedListViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BreedListScreen(
    onBreedClick: (Int) -> Unit,
    onFavoritesClick: () -> Unit,
    viewModel: BreedListViewModel = viewModel(
        factory = BreedViewModelFactory(AppDependencies.breedRepository)
    )
) {
    // Подписываемся на состояния из ViewModel
    val breeds by viewModel.breeds.collectAsStateWithLifecycle()
    val isLoading by viewModel.isLoading.collectAsStateWithLifecycle()
    val error by viewModel.error.collectAsStateWithLifecycle()
    val searchQuery by viewModel.searchQuery.collectAsStateWithLifecycle()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Породы собак") },
                actions = {
                    IconButton(onClick = onFavoritesClick) {
                        Icon(Icons.Default.Favorite, contentDescription = "Избранное")
                    }
                }
            )
        }
    ) { padding ->
        Column(modifier = Modifier.padding(padding)) {
            // Поле поиска
            OutlinedTextField(
                value = searchQuery,
                onValueChange = viewModel::onSearchQueryChange,
                label = { Text("Поиск по названию") },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp)
            )

            Box(modifier = Modifier.fillMaxSize()) {
                when {
                    // Загрузка
                    isLoading && breeds.isEmpty() -> {
                        CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
                    }
                    // Ошибка
                    error != null && breeds.isEmpty() -> {
                        Column(
                            modifier = Modifier.align(Alignment.Center),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(text = error!!, color = MaterialTheme.colorScheme.error)
                            Button(onClick = viewModel::refresh) {
                                Text("Повторить")
                            }
                        }
                    }
                    // Пустой список
                    breeds.isEmpty() -> {
                        Text("Ничего не найдено", modifier = Modifier.align(Alignment.Center))
                    }
                    // Успех - показываем список
                    else -> {
                        PullToRefreshBox(
                            isRefreshing = isLoading,
                            onRefresh = viewModel::refresh,
                            modifier = Modifier.fillMaxSize()
                        ) {
                            LazyColumn(
                                modifier = Modifier.fillMaxSize(),
                                contentPadding = PaddingValues(8.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                items(breeds, key = { it.id }) { breed ->
                                    BreedCard(
                                        breed = breed,
                                        onClick = { onBreedClick(breed.id) },
                                        onFavoriteClick = { viewModel.toggleFavorite(breed.id) }
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}