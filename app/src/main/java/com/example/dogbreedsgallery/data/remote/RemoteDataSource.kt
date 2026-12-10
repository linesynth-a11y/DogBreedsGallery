package com.example.dogbreedsgallery.data.remote

class RemoteDataSource(
    private val api: DogApiService = RetrofitClient.apiService
) {
    suspend fun fetchBreeds(): List<BreedDto> {
        return api.getBreeds()
    }

    suspend fun fetchBreedImages(breedId: Int): List<BreedImageDto> {
        return api.getBreedImages(breedId)
    }
}