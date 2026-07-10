package com.titan.ide.core.data.repository

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import com.titan.ide.core.data.local.dao.AIProviderDao
import com.titan.ide.core.data.local.entity.toEntity
import com.titan.ide.core.data.local.entity.toAIProvider
import com.titan.ide.core.domain.repository.AIRepository
import com.titan.ide.core.model.AIProvider
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class AIRepositoryImpl @Inject constructor(
    private val dao: AIProviderDao,
    private val dataStore: DataStore<Preferences>
) : AIRepository {

    private object Keys {
        val SELECTED_PROVIDER_ID = stringPreferencesKey("selected_provider_id")
    }

    override fun getProviders(): Flow<List<AIProvider>> {
        return dao.getProviders().map { entities ->
            entities.map { it.toAIProvider() }
        }
    }

    override suspend fun getProvider(id: String): AIProvider? {
        return dao.getProviderById(id)?.toAIProvider()
    }

    override suspend fun addProvider(provider: AIProvider) {
        dao.insertProvider(provider.toEntity())
    }

    override suspend fun updateProvider(provider: AIProvider) {
        dao.updateProvider(provider.toEntity())
    }

    override suspend fun deleteProvider(id: String) {
        dao.deleteProvider(id)
    }

    override suspend fun getSelectedProvider(): AIProvider? {
        val id = dataStore.data.map { it[Keys.SELECTED_PROVIDER_ID] }.first()
        return id?.let { getProvider(it) }
    }

    override suspend fun setSelectedProvider(id: String) {
        dataStore.edit { it[Keys.SELECTED_PROVIDER_ID] = id }
    }
}
