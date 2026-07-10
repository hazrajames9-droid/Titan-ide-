package com.titan.ide.feature.filemanager

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.titan.ide.core.domain.repository.FileRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.io.File
import javax.inject.Inject

@HiltViewModel
class FileManagerViewModel @Inject constructor(
    private val fileRepository: FileRepository
) : ViewModel() {

    private val _currentPath = MutableStateFlow("/")
    val currentPath: StateFlow<String> = _currentPath.asStateFlow()

    private val _files = MutableStateFlow<List<File>>(emptyList())
    val files: StateFlow<List<File>> = _files.asStateFlow()

    init {
        loadFiles("/")
    }

    fun navigateTo(path: String) {
        _currentPath.value = path
        loadFiles(path)
    }

    private fun loadFiles(path: String) {
        viewModelScope.launch {
            _files.value = fileRepository.getFiles(path)
        }
    }
}
