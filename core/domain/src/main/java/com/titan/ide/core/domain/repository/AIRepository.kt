package com.titan.ide.core.domain.repository

import com.titan.ide.core.model.AIProvider
import kotlinx.coroutines.flow.Flow

interface AIRepository {
    fun getProviders(): Flow<List<AIProvider>>
    suspend fun getProvider(id: String): AIProvider?
    suspend fun addProvider(provider: AIProvider)
    suspend fun updateProvider(provider: AIProvider)
    suspend fun deleteProvider(id: String)
    suspend fun getSelectedProvider(): AIProvider?
    suspend fun setSelectedProvider(id: String)
}
