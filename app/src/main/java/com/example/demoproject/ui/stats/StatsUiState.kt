package com.example.demoproject.ui.stats

import com.example.demoproject.domain.AppError

sealed interface PlatformState {
    data object Loading : PlatformState
    data class Success(val solved: Int) : PlatformState
    data class Error(val error: AppError) : PlatformState
}

data class StatsUiState(
    val codeforces: PlatformState = PlatformState.Loading,
    val leetcode: PlatformState = PlatformState.Loading
)