package com.titan.ide.core.model

import kotlinx.serialization.Serializable

@Serializable
data class Project(
    val id: String,
    val name: String,
    val path: String,
    val lastAccessed: Long,
    val isPinned: Boolean = false,
    val description: String? = null,
    val type: ProjectType = ProjectType.ANDROID
)

enum class ProjectType {
    ANDROID, KOTLIN, JAVA, PYTHON, JAVASCRIPT
}
