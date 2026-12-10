package com.example.dogbreedsgallery.data.remote

import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory
import java.util.concurrent.TimeUnit
import android.util.Log

object RetrofitClient {
    private const val BASE_URL = "https://api.thedogapi.com/v1/"
    private const val API_KEY = "live_D0XKaELa1sMRM2Wbf8bnLwyz1a4W9QgkIjGnQHtDaMwStTHEKRoxorBC6H1kkRSZ"


    private val moshi = Moshi.Builder()
        .add(KotlinJsonAdapterFactory())
        .build()

    private val loggingInterceptor = HttpLoggingInterceptor { message ->
        Log.d("OkHttp", message) // <-- Принудительно пишем в Logcat
    }.apply {
        level = HttpLoggingInterceptor.Level.BODY
    }

    val apiService: DogApiService by lazy {
        // 1. Логирование (BODY покажет полный текст ошибки в Logcat)
        val loggingInterceptor = HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
        }

        // 2. Клиент OkHttp
        val client = OkHttpClient.Builder()
            .connectTimeout(30, TimeUnit.SECONDS)
            .readTimeout(30, TimeUnit.SECONDS)
            .addInterceptor(loggingInterceptor) // <-- Добавляем первым
            .apply {
                if (API_KEY.isNotBlank()) {
                    addInterceptor { chain ->
                        val request = chain.request().newBuilder()
                            .addHeader("x-api-key", API_KEY)
                            .build()
                        chain.proceed(request)
                    }
                }
            }
            .build()

        // 3. Retrofit
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(MoshiConverterFactory.create(moshi))
            .client(client)
            .build()
            .create(DogApiService::class.java)
    }
}