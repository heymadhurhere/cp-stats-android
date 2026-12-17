package com.example.demoproject.data.local.dao

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import com.example.demoproject.data.local.entity.ProfileEntity
import com.example.demoproject.data.local.entity.StatsEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface StatsDao {
    @Query("SELECT * FROM stats")
    fun observeAll(): Flow<List<StatsEntity>>

    // TODO 2: an upsert function that takes stats: StatsEntity
    @Upsert
    suspend fun upsert(stats: StatsEntity)
}