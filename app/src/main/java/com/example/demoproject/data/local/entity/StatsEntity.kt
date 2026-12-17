package com.example.demoproject.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.demoproject.domain.Platform

@Entity(tableName = "stats")
data class StatsEntity(
    @PrimaryKey val platform: Platform,
    val handle: String,
    // TODO 1: solved (Int) and updatedAtMillis (Long)
    val solved: Int,
    val updatedAtMillis: Long
)