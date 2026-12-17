package com.example.demoproject.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class LeetCodeResponse(
    val totalSolved: Int? = null
)