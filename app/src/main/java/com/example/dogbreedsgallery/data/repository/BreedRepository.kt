package com.example.dogbreedsgallery.data.repository

import com.example.dogbreedsgallery.data.local.BreedEntity
import kotlinx.coroutines.flow.Flow

interface BreedRepository {
    fun getBreeds(): Flow<List<BreedEntity>>
    fun getFavoriteBreeds(): Flow<List<BreedEntity>>
    fun searchBreeds(query: String): Flow<List<BreedEntity>>
    suspend fun getBreedById(id: Int): BreedEntity?
    suspend fun refreshBreeds()
    suspend fun toggleFavorite(breedId: Int)
}