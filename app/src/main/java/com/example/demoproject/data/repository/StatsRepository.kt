package com.example.demoproject.data.repository

import com.example.demoproject.data.local.dao.StatsDao
import com.example.demoproject.data.local.entity.StatsEntity
import com.example.demoproject.data.remote.CodeforcesApi
import com.example.demoproject.data.remote.LeetCodeApi
import com.example.demoproject.domain.Platform
import com.example.demoproject.domain.UserNotFoundException
import com.example.demoproject.domain.countSolvedProblems
import kotlinx.coroutines.flow.Flow

class StatsRepository(
    private val codeforcesApi: CodeforcesApi,
    private val leetCodeApi: LeetCodeApi,
    private val statsDao: StatsDao
) {

    fun observeStats(): Flow<List<StatsEntity>> = statsDao.observeAll()

    suspend fun refreshCodeforces(handle: String) {
        val solved = fetchCodeforcesSolved(handle)
        save(Platform.CODEFORCES, handle, solved)
    }

    suspend fun refreshLeetCode(username: String) {
        // TODO 4: the same two lines, for LeetCode
        val solved = fetchLeetCodeSolved(username)
        save(Platform.LEETCODE, username, solved)
    }

    private suspend fun save(platform: Platform, handle: String, solved: Int) {
        statsDao.upsert(
            StatsEntity(
                platform = platform,
                handle = handle,
                solved = solved,
                updatedAtMillis = System.currentTimeMillis()
            )
        )
    }
    suspend fun fetchCodeforcesSolved(handle: String): Int {
        val response = codeforcesApi.getUserStatus(handle)
        return countSolvedProblems(response.result.orEmpty())
    }

    suspend fun fetchLeetCodeSolved(username: String): Int {
        val response = leetCodeApi.getProfile(username)
        return response.totalSolved ?: throw UserNotFoundException()
    }
}
