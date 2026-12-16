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
    private var loadedHandle: String? = null

    fun load(handle: String) {
        if (handle == loadedHandle) return
        loadedHandle = handle
        fetch(handle)
    }

    fun retry() {
        val handle = loadedHandle ?: return
        fetch(handle)
    }

    private fun fetch(handle: String) {
        viewModelScope.launch {
            _uiState.update { it.copy(codeforces = PlatformState.Loading) }
            try {
                val solved = repository.fetchCodeforcesSolved(handle)
                _uiState.update { it.copy(codeforces = PlatformState.Success(solved)) }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                _uiState.update { it.copy(codeforces = PlatformState.Error(e.toAppError())) }
            }
        }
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