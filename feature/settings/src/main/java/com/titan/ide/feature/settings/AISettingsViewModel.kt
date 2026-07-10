package com.titan.ide.feature.settings

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.titan.ide.core.domain.repository.AIRepository
import com.titan.ide.core.model.AIProvider
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AISettingsViewModel @Inject constructor(
    private val aiRepository: AIRepository
) : ViewModel() {

    private val _providers = MutableStateFlow<List<AIProvider>>(emptyList())
    val providers: StateFlow<List<AIProvider>> = _providers.asStateFlow()

    init {
        viewModelScope.launch {
            aiRepository.getProviders().collect {
                _providers.value = it
            }
        }
    }

    fun deleteProvider(id: String) {
        viewModelScope.launch {
            aiRepository.deleteProvider(id)
        }
    }
}
