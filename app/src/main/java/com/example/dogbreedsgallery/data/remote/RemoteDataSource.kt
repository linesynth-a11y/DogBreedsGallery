package com.example.dogbreedsgallery.data.remote

import com.example.dogbreedsgallery.data.remote.dto.BreedDto
import com.example.dogbreedsgallery.data.remote.dto.BreedImageDto

class RemoteDataSource(private val api: DogApiService = RetrofitClient.apiService) {
    suspend fun fetchBreeds(): List<BreedDto> = api.getBreeds()
    suspend fun fetchBreedImages(breedId: Int): List<BreedImageDto> =
        api.getBreedImages(breedId)
}