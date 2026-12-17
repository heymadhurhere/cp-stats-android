package com.example.demoproject.ui.stats

import com.example.demoproject.data.local.entity.StatsEntity
import com.example.demoproject.domain.AppError

sealed interface PlatformState {
    data object Loading : PlatformState
    data class Ready(
        val solved: Int,
        val lastUpdatedMillis: Long,
        val refreshError: AppError? = null
    ) : PlatformState
    data class Error(val error: AppError) : PlatformState
}

data class StatsUiState(
    val codeforces: PlatformState = PlatformState.Loading,
    val leetcode: PlatformState = PlatformState.Loading
)

fun toPlatformState(cached: StatsEntity?, error: AppError?): PlatformState = when {
    cached != null -> PlatformState.Ready(cached.solved, cached.updatedAtMillis, error)
    // TODO 1: if there is an error, return PlatformState.Error with it
    error != null -> PlatformState.Error(error)
    else -> PlatformState.Loading
}