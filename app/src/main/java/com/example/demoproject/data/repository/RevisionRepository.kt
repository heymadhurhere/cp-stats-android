package com.example.demoproject.data.repository

import com.example.demoproject.data.local.dao.RevisionLinkDao
import com.example.demoproject.data.local.entity.RevisionLinkEntity
import com.example.demoproject.domain.Platform
import kotlinx.coroutines.flow.Flow

class RevisionRepository (private val dao: RevisionLinkDao) {
    val links: Flow<List<RevisionLinkEntity>> = dao.observeAll()

    suspend fun save(url: String) {
        dao.insert(
            RevisionLinkEntity(
                url = url,
                platform = Platform.OTHER,
                label = url,
                createdAtMillis = System.currentTimeMillis()
            )
        )
    }

    suspend fun delete(link: RevisionLinkEntity) = dao.delete(link)

    suspend fun clearAll() = dao.deleteAll()
}