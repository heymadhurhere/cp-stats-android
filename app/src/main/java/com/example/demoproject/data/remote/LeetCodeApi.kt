package com.example.demoproject.data.remote

import com.example.demoproject.data.remote.dto.LeetCodeResponse
import retrofit2.http.GET
import retrofit2.http.Path

interface LeetCodeApi {
    @GET("{username}")
    suspend fun getProfile(@Path("username") username: String): LeetCodeResponse
}