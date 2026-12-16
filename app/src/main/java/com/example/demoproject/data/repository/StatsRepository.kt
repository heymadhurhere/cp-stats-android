package com.example.demoproject.data.repository

import com.example.demoproject.data.remote.CodeforcesApi
import com.example.demoproject.data.remote.LeetCodeApi
import com.example.demoproject.domain.UserNotFoundException
import com.example.demoproject.domain.countSolvedProblems

class StatsRepository(
    private val codeforcesApi: CodeforcesApi,
    private val leetCodeApi: LeetCodeApi
) {
    suspend fun fetchCodeforcesSolved(handle: String): Int {
        val response = codeforcesApi.getUserStatus(handle)
        return countSolvedProblems(response.result.orEmpty())
    }

    suspend fun fetchLeetCodeSolved(username: String): Int {
        val response = leetCodeApi.getProfile(username)
        return response.totalSolved ?: throw UserNotFoundException()
    }
}
