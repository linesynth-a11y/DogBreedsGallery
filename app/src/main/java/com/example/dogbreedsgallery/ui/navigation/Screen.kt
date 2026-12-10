package com.example.dogbreedsgallery.ui.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

@Serializable
sealed interface Screen : NavKey {
    @Serializable
    data object BreedList : Screen

    @Serializable
    data class BreedDetail(val breedId: Int) : Screen

    @Serializable
    data object Favorites : Screen
}