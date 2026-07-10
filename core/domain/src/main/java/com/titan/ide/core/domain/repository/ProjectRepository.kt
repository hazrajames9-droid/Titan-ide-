package com.titan.ide.core.domain.repository

import com.titan.ide.core.model.Project
import kotlinx.coroutines.flow.Flow

interface ProjectRepository {
    fun getProjects(): Flow<List<Project>>
    suspend fun getProject(id: String): Project?
    suspend fun addProject(project: Project)
    suspend fun updateProject(project: Project)
    suspend fun deleteProject(project: Project)
    suspend fun pinProject(id: String, isPinned: Boolean)
}
