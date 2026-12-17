package com.example.demoproject.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.demoproject.CpStatsApp
import com.example.demoproject.data.local.entity.ProfileEntity
import com.example.demoproject.data.repository.ProfileRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

sealed interface StartState {
    data object Loading : StartState
    data object NeedsUsernames : StartState
    data class Ready(val profile: ProfileEntity) : StartState
}

class MainViewModel(private val repository: ProfileRepository) : ViewModel() {

    val startState: StateFlow<StartState> = repository.profile
        .map { profile ->
            if (profile == null) StartState.NeedsUsernames else StartState.Ready(profile)
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), StartState.Loading)

    fun saveUsernames(cf: String, lc: String) {
        // TODO 1: save them with the repository
        viewModelScope.launch { repository.save(cf, lc) }
    }

    companion object {
        val Factory = viewModelFactory {
            initializer {
                val app = this[APPLICATION_KEY] as CpStatsApp
                MainViewModel(app.container.profileRepository)
            }
        }
    }
}