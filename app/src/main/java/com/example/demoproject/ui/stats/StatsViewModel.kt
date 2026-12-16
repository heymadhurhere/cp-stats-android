package com.example.demoproject.ui.stats

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.demoproject.CpStatsApp
import com.example.demoproject.data.repository.StatsRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import retrofit2.HttpException
import java.io.IOException

data class StatsUiState(
    val codeforcesSolved: Int? = null,
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)

class StatsViewModel (private val repository: StatsRepository) : ViewModel() {
    private val _uiState = MutableStateFlow(StatsUiState())
    val uiState: StateFlow<StatsUiState> = _uiState.asStateFlow()
    private var loadedHandle: String? = null

    fun load(handle: String) {
        if (handle == loadedHandle) return      // already loaded, so skip
        loadedHandle = handle
        Log.d("CF", "Downloading")
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, errorMessage = null) }
            try {
                val solved = repository.fetchCodeforcesSolved(handle)
                _uiState.update { it.copy(codeforcesSolved = solved, isLoading = false) }
            } catch (e: HttpException) {
                _uiState.update { it.copy(isLoading = false, errorMessage = "Server error ${e.code()}") }
            } catch (e: IOException) {
                // TODO 2: the same, with the message "Network problem"
                _uiState.update { it.copy(isLoading = false, errorMessage = "Network Problem") }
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