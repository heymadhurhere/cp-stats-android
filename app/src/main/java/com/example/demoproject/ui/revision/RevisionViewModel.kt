package com.example.demoproject.ui.revision

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.demoproject.CpStatsApp
import com.example.demoproject.data.local.entity.RevisionLinkEntity
import com.example.demoproject.data.repository.RevisionRepository
import com.example.demoproject.domain.LinkParseResult
import com.example.demoproject.domain.parseLink
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class RevisionViewModel (private val repository: RevisionRepository) : ViewModel() {
    val links: StateFlow<List<RevisionLinkEntity>> = repository.links
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    private val _inputError = MutableStateFlow<String?>(null)
    val inputError: StateFlow<String?> = _inputError.asStateFlow()

    fun addLink(text: String, onSaved: () -> Unit) {
        when (val result = parseLink(text)) {
            is LinkParseResult.Invalid -> _inputError.value = result.reason
            is LinkParseResult.Valid -> viewModelScope.launch {
                if (repository.save(result)) {
                    _inputError.value = null
                    onSaved()
                } else {
                    // TODO 2: show the error "Already in your list"
                    _inputError.value = "Already in your list"
                }
            }
        }
    }

    fun clearError() {
        _inputError.value = null
    }

    fun delete(link: RevisionLinkEntity) {
        viewModelScope.launch { repository.delete(link) }
    }

    fun clearAll() {
        viewModelScope.launch { repository.clearAll() }
    }

    companion object {
        val Factory = viewModelFactory {
            initializer {
                val app = this[APPLICATION_KEY] as CpStatsApp
                RevisionViewModel(app.container.revisionRepository)
            }
        }
    }
}