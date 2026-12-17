package com.example.demoproject.ui.stats

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.demoproject.CpStatsApp
import com.example.demoproject.data.repository.ProfileRepository
import com.example.demoproject.data.repository.StatsRepository
import com.example.demoproject.domain.AppError
import com.example.demoproject.domain.Platform
import com.example.demoproject.domain.toAppError
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.filterNotNull
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.joinAll
import kotlinx.coroutines.launch
import kotlin.coroutines.cancellation.CancellationException

class StatsViewModel(
    private val repository: StatsRepository,
    profileRepository: ProfileRepository
) : ViewModel() {

    private val refreshErrors = MutableStateFlow<Map<Platform, AppError>>(emptyMap())
    private val jobs = mutableMapOf<Platform, Job>()

    val uiState: StateFlow<StatsUiState> = combine(
        profileRepository.profile.filterNotNull(),
        repository.observeStats(),
        refreshErrors
    ) { profile, saved, errors ->
        StatsUiState(
            codeforces = toPlatformState(
                saved.find { it.platform == Platform.CODEFORCES && it.handle == profile.codeforcesHandle },
                errors[Platform.CODEFORCES]
            ),
            // TODO 1: leetcode, in the same way
            leetcode = toPlatformState(
                saved.find { it.platform == Platform.LEETCODE && it.handle == profile.leetcodeUsername },
                errors[Platform.LEETCODE]
            )
        )
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), StatsUiState())

    private var cfHandle: String? = null
    private var lcUsername: String? = null

    fun load(cf: String, lc: String) {
        if (cf == cfHandle && lc == lcUsername) return
        cfHandle = cf
        lcUsername = lc
        retryCodeforces()
        retryLeetCode()
    }

    private val _isRefreshing = MutableStateFlow(false)
    val isRefreshing: StateFlow<Boolean> = _isRefreshing.asStateFlow()

    fun refreshAll() {
        if (_isRefreshing.value) return
        viewModelScope.launch {
            _isRefreshing.value = true
            retryCodeforces()
            // TODO 1: refresh LeetCode too
            retryLeetCode()
            delay(500)
            jobs.values.toList().joinAll()
            // TODO 2: the refresh is finished, so set _isRefreshing back to false
            _isRefreshing.value = false
        }
    }

    fun retryCodeforces() {
        val handle = cfHandle ?: return
        refresh(Platform.CODEFORCES) { repository.refreshCodeforces(handle) }
    }

    fun retryLeetCode() {
        // TODO 2: the same two lines, for LeetCode
        val username = lcUsername ?: return
        refresh(Platform.LEETCODE) { repository.refreshLeetCode(username) }
    }

    private fun refresh(platform: Platform, block: suspend () -> Unit) {
        jobs[platform]?.cancel()
        jobs[platform] = viewModelScope.launch {
            refreshErrors.update { it - platform }
            try {
                block()
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                refreshErrors.update { it + (platform to e.toAppError()) }
            }
        }
    }

    companion object {
        val Factory = viewModelFactory {
            initializer {
                val app = this[APPLICATION_KEY] as CpStatsApp
                StatsViewModel(app.container.statsRepository, app.container.profileRepository)
            }
        }
    }
}
