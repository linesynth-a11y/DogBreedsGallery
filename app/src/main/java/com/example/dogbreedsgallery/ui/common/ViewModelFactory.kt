package com.example.dogbreedsgallery.ui.common

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.dogbreedsgallery.data.repository.BreedRepository
import com.example.dogbreedsgallery.ui.viewmodel.BreedDetailViewModel
import com.example.dogbreedsgallery.ui.viewmodel.BreedListViewModel
import com.example.dogbreedsgallery.ui.viewmodel.FavoriteViewModel

class BreedViewModelFactory(
    private val repository: BreedRepository
) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return when {
            modelClass.isAssignableFrom(BreedListViewModel::class.java) ->
                BreedListViewModel(repository) as T
            modelClass.isAssignableFrom(FavoriteViewModel::class.java) ->
                FavoriteViewModel(repository) as T
            else -> throw IllegalArgumentException("Unknown ViewModel: ${modelClass.name}")
        }
    }
}
class BreedDetailViewModelFactory(
    private val repository: BreedRepository,
    private val breedId: Int
) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(BreedDetailViewModel::class.java)) {
            return BreedDetailViewModel(repository, breedId) as T
        }
        throw IllegalArgumentException("Unknown ViewModel: ${modelClass.name}")
    }
}