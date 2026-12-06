package com.android.releasejitda

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

enum class ReleaseJitdaScreen { Home, Write, Done }

data class ReleaseJitdaUiState(
    val screen: ReleaseJitdaScreen = ReleaseJitdaScreen.Home,
    val entry: String = ""
) {
    val canDiscard: Boolean get() = entry.isNotBlank()
}

class ReleaseJitdaViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(ReleaseJitdaUiState())
    val uiState: StateFlow<ReleaseJitdaUiState> = _uiState.asStateFlow()

    fun startWriting() {
        _uiState.update { it.copy(screen = ReleaseJitdaScreen.Write, entry = "") }
    }

    fun updateEntry(value: String) {
        _uiState.update { it.copy(entry = value) }
    }

    fun returnHome() {
        _uiState.update { it.copy(screen = ReleaseJitdaScreen.Home) }
    }

    fun discardEntry() {
        if (!_uiState.value.canDiscard) return
        // The written text is removed immediately and is never persisted.
        _uiState.value = ReleaseJitdaUiState(screen = ReleaseJitdaScreen.Done)
    }

    fun startAgain() {
        _uiState.value = ReleaseJitdaUiState(screen = ReleaseJitdaScreen.Home)
    }
}
