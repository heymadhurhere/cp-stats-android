package com.example.demoproject.data.repository

import com.example.demoproject.data.remote.CodeforcesApi
import com.example.demoproject.domain.countSolvedProblems

class StatsRepository(private val codeforcesApi: CodeforcesApi) {
    suspend fun fetchCodeforcesSolved(handle: String): Int {
        val response = codeforcesApi.getUserStatus(handle)
        return countSolvedProblems(response.result.orEmpty())
    }
}
