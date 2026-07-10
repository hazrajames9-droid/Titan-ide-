package com.titan.ide.feature.ai

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.titan.ide.core.domain.repository.AIRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AIChatViewModel @Inject constructor(
    private val aiRepository: AIRepository
) : ViewModel() {

    private val _messages = MutableStateFlow<List<ChatMessage>>(emptyList())
    val messages: StateFlow<List<ChatMessage>> = _messages.asStateFlow()

    fun sendMessage(content: String) {
        val userMessage = ChatMessage(content, true)
        _messages.value = _messages.value + userMessage
        
        viewModelScope.launch {
            val provider = aiRepository.getSelectedProvider()
            if (provider == null) {
                _messages.value = _messages.value + ChatMessage("Please configure an AI provider in Settings first.", false)
                return@launch
            }
            
            // TODO: Call AI API using Retrofit
            _messages.value = _messages.value + ChatMessage("AI response from ${provider.name} will appear here.", false)
        }
    }
}
