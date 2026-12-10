package com.example.dogbreedsgallery

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.example.dogbreedsgallery.di.AppDependencies
import com.example.dogbreedsgallery.ui.navigation.Screen
import com.example.dogbreedsgallery.ui.screens.BreedDetailScreen
import com.example.dogbreedsgallery.ui.screens.BreedListScreen
import com.example.dogbreedsgallery.ui.screens.FavoriteScreen
import com.example.dogbreedsgallery.ui.theme.DogBreedsGalleryTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // 1. Инициализируем зависимости (Room, Retrofit, Repository)
        AppDependencies.init(this)

        enableEdgeToEdge()

        setContent {
            DogBreedsGalleryTheme {
                // 2. Запускаем навигацию
                AppNavigation()
            }
        }
    }
}

@Composable
fun AppNavigation() {
    // Стек навигации, начинается с главного экрана
    val backStack = rememberNavBackStack(Screen.BreedList)

    // NavDisplay управляет переходами между экранами
    NavDisplay(
        backStack = backStack,
        onBack = { backStack.removeLastOrNull() },
        entryProvider = entryProvider {
            // Главный экран
            entry<Screen.BreedList> {
                BreedListScreen(
                    onBreedClick = { id -> backStack.add(Screen.BreedDetail(id)) },
                    onFavoritesClick = { backStack.add(Screen.Favorites) }
                )
            }

            // Экран деталей породы
            entry<Screen.BreedDetail> { screen ->
                BreedDetailScreen(
                    breedId = screen.breedId,
                    onBack = { backStack.removeLastOrNull() }
                )
            }

            // Экран избранного
            entry<Screen.Favorites> {
                FavoriteScreen(
                    onBreedClick = { id -> backStack.add(Screen.BreedDetail(id)) },
                    onBack = { backStack.removeLastOrNull() }
                )
            }
        }
    )
}