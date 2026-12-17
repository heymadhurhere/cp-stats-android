package com.example.demoproject.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "profile")
data class ProfileEntity(
    @PrimaryKey val id: Int = 0,
    // TODO 1: codeforcesHandle and leetcodeUsername, both text
    val codeforcesHandle: String,
    val leetcodeUsername: String
)