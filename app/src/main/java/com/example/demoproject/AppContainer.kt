package com.example.demoproject

import android.content.Context
import android.provider.ContactsContract
import androidx.room.Room
import com.example.demoproject.data.local.AppDatabase
import com.example.demoproject.data.local.MIGRATION_1_2
import com.example.demoproject.data.local.MIGRATION_2_3
import com.example.demoproject.data.remote.CodeforcesApi
import com.example.demoproject.data.remote.LeetCodeApi
import com.example.demoproject.data.repository.ProfileRepository
import com.example.demoproject.data.repository.RevisionRepository
import com.example.demoproject.data.repository.StatsRepository
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory
import java.util.concurrent.TimeUnit

class AppContainer(context: Context) {
    private val database = Room.databaseBuilder(
        context,
        AppDatabase::class.java,
        "cp_stats.db"
    ).addMigrations(MIGRATION_1_2, MIGRATION_2_3).build()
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

    val profileRepository = ProfileRepository(database.profileDao())

    val revisionRepository = RevisionRepository(database.revisionLinkDao())
    val statsRepository = StatsRepository(codeforcesApi, leetCodeApi, database.statsDao())
}
