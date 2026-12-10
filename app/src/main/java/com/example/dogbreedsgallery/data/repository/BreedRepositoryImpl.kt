package com.example.dogbreedsgallery.data.repository

import com.example.dogbreedsgallery.data.local.BreedEntity
import com.example.dogbreedsgallery.data.local.LocalDataSource
import com.example.dogbreedsgallery.data.remote.RemoteDataSource
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first

class BreedRepositoryImpl(
    private val remote: RemoteDataSource,
    private val local: LocalDataSource
) : BreedRepository {

    override fun getBreeds(): Flow<List<BreedEntity>> = local.getAllBreeds()
    override fun getFavoriteBreeds(): Flow<List<BreedEntity>> = local.getFavoriteBreeds()
    override fun searchBreeds(query: String): Flow<List<BreedEntity>> = local.searchBreeds(query)
    override suspend fun getBreedById(id: Int): BreedEntity? = local.getBreedById(id)

    override suspend fun refreshBreeds() {
        try {
            val remoteBreeds = remote.fetchBreeds()
            val existingFavorites = local.getAllBreeds().first().associate { it.id to it.isFavorite }
            val entities = remoteBreeds.map { dto ->
                BreedEntity(
                    id = dto.id,
                    name = dto.name,
                    temperament = dto.temperament ?: "",
                    origin = dto.origin,
                    lifeSpan = dto.lifeSpan ?: "",
                    description = dto.description,
                    imageUrl = dto.image?.url ?: "",
                    isFavorite = existingFavorites[dto.id] ?: false
                )
            }
            local.saveBreeds(entities)
        } catch (e: Exception) {
            throw e
        }
    }

    override suspend fun toggleFavorite(breedId: Int) {
        val breed = local.getBreedById(breedId) ?: return
        local.setFavorite(breedId, !breed.isFavorite)
    }
}