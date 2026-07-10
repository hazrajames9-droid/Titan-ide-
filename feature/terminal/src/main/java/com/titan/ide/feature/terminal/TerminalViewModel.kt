package com.titan.ide.feature.terminal

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class TerminalViewModel @Inject constructor() : ViewModel() {
    private val _logs = MutableStateFlow<List<String>>(listOf("Welcome to Titan Terminal", "type 'help' for commands"))
    val logs: StateFlow<List<String>> = _logs.asStateFlow()

    fun executeCommand(command: String) {
        // TODO: Implement command execution
    }
}
