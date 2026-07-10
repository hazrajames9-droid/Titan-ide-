package com.titan.ide.core.data.repository

import com.titan.ide.core.data.local.dao.ProjectDao
import com.titan.ide.core.data.local.entity.toEntity
import com.titan.ide.core.data.local.entity.toProject
import com.titan.ide.core.domain.repository.ProjectRepository
import com.titan.ide.core.model.Project
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class ProjectRepositoryImpl @Inject constructor(
    private val dao: ProjectDao
) : ProjectRepository {
    override fun getProjects(): Flow<List<Project>> {
        return dao.getProjects().map { entities ->
            entities.map { it.toProject() }
        }
    }

    override suspend fun getProject(id: String): Project? {
        return dao.getProjectById(id)?.toProject()
    }

    override suspend fun addProject(project: Project) {
        dao.insertProject(project.toEntity())
    }

    override suspend fun updateProject(project: Project) {
        dao.updateProject(project.toEntity())
    }

    override suspend fun deleteProject(project: Project) {
        dao.deleteProject(project.toEntity())
    }

    override suspend fun pinProject(id: String, isPinned: Boolean) {
        dao.pinProject(id, isPinned)
    }
}
