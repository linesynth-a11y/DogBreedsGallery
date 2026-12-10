package com.example.dogbreedsgallery.ui.screens

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

@Composable
fun FavoriteScreen(
    onBreedClick: (Int) -> Unit,
    onBack: () -> Unit
) {
    Text("Экран избранного")
}