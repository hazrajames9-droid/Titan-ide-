package com.titan.ide.core.data.service

import com.titan.ide.core.domain.service.BuildService
import com.titan.ide.core.domain.service.BuildStatus
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class BuildServiceImpl @Inject constructor() : BuildService {
    override fun buildProject(projectPath: String): Flow<BuildStatus> = flow {
        emit(BuildStatus.Running(0.1f, "Initializing Gradle..."))
        delay(1000)
        emit(BuildStatus.Running(0.4f, "Compiling Kotlin files..."))
        delay(2000)
        emit(BuildStatus.Running(0.8f, "Packaging APK..."))
        delay(1000)
        emit(BuildStatus.Success("$projectPath/build/outputs/apk/debug/app-debug.apk"))
    }

    override fun cleanProject(projectPath: String) {
        // Implement clean logic
    }
}
