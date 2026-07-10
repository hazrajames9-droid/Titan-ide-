package com.titan.ide.feature.git

import androidx.lifecycle.ViewModel
import com.titan.ide.core.domain.repository.GitRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class GitViewModel @Inject constructor(
    private val gitRepository: GitRepository
) : ViewModel() {
    // Git logic
}
