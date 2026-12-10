package com.example.dogbreedsgallery.ui.screens

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.dogbreedsgallery.data.repository.BreedRepository
import com.example.dogbreedsgallery.ui.viewmodel.BreedDetailViewModel

class BreedDetailViewModelFactory(
    private val repository: BreedRepository,
    private val breedId: Int
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(BreedDetailViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return BreedDetailViewModel(repository, breedId) as T
        }
        throw IllegalArgumentException("Unknown ViewModel")
    }
}