package com.example.productslist.data.remote

import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory

object Network {
    private const val BASE_URL = "https://dummyjson.com/"
    private val json: Json =  Json { ignoreUnknownKeys = true }

    val api: DummyApi by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(json.asConverterFactory("application/json".toMediaType()))
            .build()
            .create(DummyApi::class.java)
    }
}