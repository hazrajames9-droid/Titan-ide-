package com.titan.ide.core.domain.service

import kotlinx.coroutines.flow.Flow

interface BuildService {
    fun buildProject(projectPath: String): Flow<BuildStatus>
    fun cleanProject(projectPath: String)
}

sealed class BuildStatus {
    object Idle : BuildStatus()
    data class Running(val progress: Float, val message: String) : BuildStatus()
    data class Success(val apkPath: String) : BuildStatus()
    data class Error(val message: String) : BuildStatus()
}
