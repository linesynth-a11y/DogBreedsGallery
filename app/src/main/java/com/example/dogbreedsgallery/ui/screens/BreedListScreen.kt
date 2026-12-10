package com.example.dogbreedsgallery.ui.screens

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

@Composable
fun BreedListScreen(
    onBreedClick: (Int) -> Unit,
    onFavoritesClick: () -> Unit
) {
    Text("Главный экран со списком пород")
}