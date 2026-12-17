package com.example.demoproject.ui.revision

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.demoproject.CpStatsApp
import com.example.demoproject.data.local.entity.RevisionLinkEntity
import com.example.demoproject.data.repository.RevisionRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class RevisionViewModel (private val repository: RevisionRepository) : ViewModel() {
    val links: StateFlow<List<RevisionLinkEntity>> = repository.links
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    fun addLink(text: String) {
        val url = text.trim()
        if (url.isEmpty()) return
        viewModelScope.launch { repository.save(url) }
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