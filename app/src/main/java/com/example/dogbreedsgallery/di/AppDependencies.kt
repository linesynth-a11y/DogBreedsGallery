package com.example.dogbreedsgallery.di

import android.content.Context
import androidx.room.Room
import com.example.dogbreedsgallery.data.local.AppDatabase
import com.example.dogbreedsgallery.data.local.LocalDataSource
import com.example.dogbreedsgallery.data.remote.RemoteDataSource
import com.example.dogbreedsgallery.data.repository.BreedRepository
import com.example.dogbreedsgallery.data.repository.BreedRepositoryImpl

object AppDependencies {
    private lateinit var database: AppDatabase
    private lateinit var remoteDataSource: RemoteDataSource
    private lateinit var localDataSource: LocalDataSource
    lateinit var breedRepository: BreedRepository
        private set

    fun init(context: Context) {
        if (::breedRepository.isInitialized) return

        database = Room.databaseBuilder(
            context.applicationContext,
            AppDatabase::class.java,
            "dog_breeds.db"
        ).build()

        remoteDataSource = RemoteDataSource()
        localDataSource = LocalDataSource(database.breedDao())
        breedRepository = BreedRepositoryImpl(remoteDataSource, localDataSource)
    }
}