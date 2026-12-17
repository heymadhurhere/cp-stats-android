package com.example.demoproject.data.repository

import com.example.demoproject.data.local.dao.ProfileDao
import com.example.demoproject.data.local.entity.ProfileEntity
import kotlinx.coroutines.flow.Flow

class ProfileRepository(private val dao: ProfileDao) {

    val profile: Flow<ProfileEntity?> = dao.observe()

    suspend fun save(cf: String, lc: String) {
        dao.upsert(ProfileEntity(codeforcesHandle = cf, leetcodeUsername = lc))
    }
}