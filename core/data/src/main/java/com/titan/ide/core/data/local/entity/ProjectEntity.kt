package com.titan.ide.core.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.titan.ide.core.model.Project
import com.titan.ide.core.model.ProjectType

@Entity(tableName = "projects")
data class ProjectEntity(
    @PrimaryKey val id: String,
    val name: String,
    val path: String,
    val lastAccessed: Long,
    val isPinned: Boolean,
    val description: String?,
    val type: String
)

fun ProjectEntity.toProject() = Project(
    id = id,
    name = name,
    path = path,
    lastAccessed = lastAccessed,
    isPinned = isPinned,
    description = description,
    type = ProjectType.valueOf(type)
)

fun Project.toEntity() = ProjectEntity(
    id = id,
    name = name,
    path = path,
    lastAccessed = lastAccessed,
    isPinned = isPinned,
    description = description,
    type = type.name
)
