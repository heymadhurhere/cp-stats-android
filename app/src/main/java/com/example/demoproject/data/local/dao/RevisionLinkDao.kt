package com.example.demoproject.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.demoproject.data.local.entity.RevisionLinkEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface RevisionLinkDao {
    @Query("SELECT * FROM revision_links ORDER BY createdAtMillis DESC")
    fun observeAll(): Flow<List<RevisionLinkEntity>>

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insert(link: RevisionLinkEntity): Long

    @Delete
    suspend fun delete(link: RevisionLinkEntity)

    @Query("DELETE FROM revision_links")
    suspend fun deleteAll()
}