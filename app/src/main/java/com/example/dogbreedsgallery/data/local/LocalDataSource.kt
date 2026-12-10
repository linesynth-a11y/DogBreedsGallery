package com.example.dogbreedsgallery.data.local

import kotlinx.coroutines.flow.Flow

class LocalDataSource(private val dao: BreedDao) {
    fun getAllBreeds(): Flow<List<BreedEntity>> = dao.getAllBreeds()
    fun getFavoriteBreeds(): Flow<List<BreedEntity>> = dao.getFavoriteBreeds()
    fun searchBreeds(query: String): Flow<List<BreedEntity>> = dao.searchBreeds(query)
    suspend fun getBreedById(id: Int): BreedEntity? = dao.getBreedById(id)
    suspend fun saveBreeds(breeds: List<BreedEntity>) = dao.insertBreeds(breeds)
    suspend fun setFavorite(breedId: Int, isFavorite: Boolean) = dao.setFavorite(breedId, isFavorite)
}