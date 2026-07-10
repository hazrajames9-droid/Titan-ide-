package com.titan.ide.feature.projectmanager

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.titan.ide.core.domain.repository.ProjectRepository
import com.titan.ide.core.model.Project
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ProjectManagerViewModel @Inject constructor(
    private val projectRepository: ProjectRepository
) : ViewModel() {

    private val _projects = MutableStateFlow<List<Project>>(emptyList())
    val projects: StateFlow<List<Project>> = _projects.asStateFlow()

    init {
        viewModelScope.launch {
            projectRepository.getProjects().collect {
                _projects.value = it
            }
        }
    }

    fun addProject(project: Project) {
        viewModelScope.launch {
            projectRepository.addProject(project)
        }
    }

    fun deleteProject(project: Project) {
        viewModelScope.launch {
            projectRepository.deleteProject(project)
        }
    }

    fun pinProject(project: Project) {
        viewModelScope.launch {
            projectRepository.pinProject(project.id, !project.isPinned)
        }
    }
}
