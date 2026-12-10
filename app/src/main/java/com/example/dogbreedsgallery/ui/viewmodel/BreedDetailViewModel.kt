package com.example.dogbreedsgallery.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.dogbreedsgallery.data.local.BreedEntity
import com.example.dogbreedsgallery.data.repository.BreedRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class BreedDetailViewModel(
    private val repository: BreedRepository,
    private val breedId: Int
) : ViewModel() {

    private val _breed = MutableStateFlow<BreedEntity?>(null)
    val breed: StateFlow<BreedEntity?> = _breed.asStateFlow()

    private val _isFavorite = MutableStateFlow(false)
    val isFavorite: StateFlow<Boolean> = _isFavorite.asStateFlow()

    init {
        viewModelScope.launch {
            repository.getBreeds().collect { list ->
                val b = list.find { it.id == breedId }
                _breed.value = b
                _isFavorite.value = b?.isFavorite ?: false
            }
        }
    }

    fun toggleFavorite() {
        viewModelScope.launch {
            repository.toggleFavorite(breedId)
        }
    }
}