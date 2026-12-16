package com.example.demoproject.data.remote

import com.example.demoproject.data.remote.dto.CfResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface CodeforcesApi {
    @GET("user.status")
    suspend fun getUserStatus(@Query("handle") handle: String): CfResponse
}