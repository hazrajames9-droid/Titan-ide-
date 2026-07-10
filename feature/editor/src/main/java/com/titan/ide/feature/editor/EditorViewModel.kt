package com.titan.ide.feature.editor

import androidx.lifecycle.ViewModel
import com.titan.ide.core.domain.repository.FileRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class EditorViewModel @Inject constructor(
    private val fileRepository: FileRepository
) : ViewModel() {
    // Implement editor logic here
}
