package com.example.demoproject.ui.stats

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.demoproject.CpStatsApp
import com.example.demoproject.data.repository.StatsRepository
import com.example.demoproject.domain.toAppError
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlin.coroutines.cancellation.CancellationException

class StatsViewModel (private val repository: StatsRepository) : ViewModel() {
    private val _uiState = MutableStateFlow(StatsUiState())
    val uiState: StateFlow<StatsUiState> = _uiState.asStateFlow()

    private var cfHandle: String? = null
    private var lcUsername: String? = null

    fun load(cf: String, lc: String) {
        if (cf == cfHandle && lc == lcUsername) return
        cfHandle = cf
        lcUsername = lc
        fetchCodeforces(cf)
        fetchLeetCode(lc)
    }

    fun retryCodeforces() {
        cfHandle?.let { fetchCodeforces(it) }
    }

    fun retryLeetCode() {
        lcUsername?.let { fetchLeetCode(it) }
    }

    private fun fetchCodeforces(handle: String) {
        viewModelScope.launch {
            _uiState.update { it.copy(codeforces = PlatformState.Loading) }
            val result = fetchState { repository.fetchCodeforcesSolved(handle) }
            _uiState.update { it.copy(codeforces = result) }
        }
    }

    private fun fetchLeetCode(username: String) {
        viewModelScope.launch {
            _uiState.update { it.copy(leetcode = PlatformState.Loading) }
            val result = fetchState { repository.fetchLeetCodeSolved(username) }
            _uiState.update { it.copy(leetcode = result) }
        }
    }

    private suspend fun fetchState(block: suspend () -> Int): PlatformState =
        try {
            PlatformState.Ready(block(), System.currentTimeMillis())
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            PlatformState.Error(e.toAppError())
        }

    companion object {
        val Factory = viewModelFactory {
            initializer {
                val app = this[APPLICATION_KEY] as CpStatsApp
                StatsViewModel(app.container.statsRepository)
            }
        }
    }
}