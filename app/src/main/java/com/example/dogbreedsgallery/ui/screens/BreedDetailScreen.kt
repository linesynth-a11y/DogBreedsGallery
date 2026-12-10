package com.example.dogbreedsgallery.ui.screens

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

@Composable
fun BreedDetailScreen(
    breedId: Int,
    onBack: () -> Unit
) {
    Text("Экран деталей породы с ID: $breedId")
}