package com.example.demoproject.data.repository

import com.example.demoproject.data.local.dao.RevisionLinkDao
import com.example.demoproject.data.local.entity.RevisionLinkEntity
import com.example.demoproject.domain.LinkParseResult
import kotlinx.coroutines.flow.Flow

class RevisionRepository (private val dao: RevisionLinkDao) {
    val links: Flow<List<RevisionLinkEntity>> = dao.observeAll()

    suspend fun save(link: LinkParseResult.Valid): Boolean {
        val newId = dao.insert(
            RevisionLinkEntity(
                url = link.url,
                // TODO 1: platform and label, both from link
                platform = link.platform,
                label = link.label,
                createdAtMillis = System.currentTimeMillis()
            )
        )
        return newId != -1L
    }

    suspend fun delete(link: RevisionLinkEntity) = dao.delete(link)

    suspend fun clearAll() = dao.deleteAll()
}