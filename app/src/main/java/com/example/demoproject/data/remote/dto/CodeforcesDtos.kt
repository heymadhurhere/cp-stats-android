package com.example.demoproject.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class CfResponse(
    val status: String,
    val comment: String? = null,
    val result: List<CfSubmission>? = null
)

@Serializable
data class CfSubmission(
    val verdict: String? = null,
    val problem: CfProblem
)

@Serializable
data class CfProblem(
    val contestId: Int? = null,
    val index: String,
    val name: String
)
