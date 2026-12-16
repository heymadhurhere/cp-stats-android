package com.example.demoproject

import com.example.demoproject.data.remote.CodeforcesApi
import com.example.demoproject.data.repository.StatsRepository
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory

class AppContainer {
    private val json = Json { ignoreUnknownKeys = true }
    val codeforcesApi: CodeforcesApi = Retrofit.Builder()
        .baseUrl("https://codeforces.com/api/")
        .addConverterFactory(json.asConverterFactory("application/json".toMediaType()))
        .build()
        .create(CodeforcesApi::class.java)

    val statsRepository = StatsRepository(codeforcesApi)
}
