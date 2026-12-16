package com.example.demoproject

import com.example.demoproject.data.remote.CodeforcesApi
import com.example.demoproject.data.remote.LeetCodeApi
import com.example.demoproject.data.repository.StatsRepository
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory
import java.util.concurrent.TimeUnit

class AppContainer {
    private val json = Json { ignoreUnknownKeys = true }
    private val okHttpClient = OkHttpClient.Builder()
        .connectTimeout(15, TimeUnit.SECONDS)
        .readTimeout(30, TimeUnit.SECONDS)
        .build()
    val codeforcesApi: CodeforcesApi = Retrofit.Builder()
        .baseUrl("https://codeforces.com/api/")
        .client(okHttpClient)
        .addConverterFactory(json.asConverterFactory("application/json".toMediaType()))
        .build()
        .create(CodeforcesApi::class.java)

    val leetCodeApi: LeetCodeApi = Retrofit.Builder()
        .baseUrl("https://leetcode-api-faisalshohag.vercel.app/")
        .client(okHttpClient)
        .addConverterFactory(json.asConverterFactory("application/json".toMediaType()))
        .build()
        .create(LeetCodeApi::class.java)

    val statsRepository = StatsRepository(codeforcesApi, leetCodeApi)
}
