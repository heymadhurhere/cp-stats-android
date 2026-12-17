package com.example.demoproject.data.local.entity

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey
import com.example.demoproject.domain.Platform

@Entity(
    tableName = "revision_links",
    indices = [Index(value = ["url"], unique = true)]
)
data class RevisionLinkEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val url: String,
    val platform: Platform,
    val label: String,
    val createdAtMillis: Long
)
