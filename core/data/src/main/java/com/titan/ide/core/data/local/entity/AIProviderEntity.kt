package com.titan.ide.core.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.titan.ide.core.model.AIProvider

@Entity(tableName = "ai_providers")
data class AIProviderEntity(
    @PrimaryKey val id: String,
    val name: String,
    val apiKey: String,
    val baseUrl: String,
    val modelName: String,
    val organizationId: String?,
    val temperature: Float,
    val topP: Float,
    val maxTokens: Int,
    val frequencyPenalty: Float,
    val presencePenalty: Float,
    val streaming: Boolean,
    val timeout: Int,
    val retryCount: Int,
    val systemPrompt: String?
)

fun AIProviderEntity.toAIProvider() = AIProvider(
    id = id,
    name = name,
    apiKey = apiKey,
    baseUrl = baseUrl,
    modelName = modelName,
    organizationId = organizationId,
    temperature = temperature,
    topP = topP,
    maxTokens = maxTokens,
    frequencyPenalty = frequencyPenalty,
    presencePenalty = presencePenalty,
    streaming = streaming,
    timeout = timeout,
    retryCount = retryCount,
    systemPrompt = systemPrompt
)

fun AIProvider.toEntity() = AIProviderEntity(
    id = id,
    name = name,
    apiKey = apiKey,
    baseUrl = baseUrl,
    modelName = modelName,
    organizationId = organizationId,
    temperature = temperature,
    topP = topP,
    maxTokens = maxTokens,
    frequencyPenalty = frequencyPenalty,
    presencePenalty = presencePenalty,
    streaming = streaming,
    timeout = timeout,
    retryCount = retryCount,
    systemPrompt = systemPrompt
)
