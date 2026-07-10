package com.titan.ide.core.model

import kotlinx.serialization.Serializable

@Serializable
data class AIProvider(
    val id: String,
    val name: String,
    val apiKey: String,
    val baseUrl: String,
    val modelName: String,
    val organizationId: String? = null,
    val customHeaders: Map<String, String> = emptyMap(),
    val temperature: Float = 0.7f,
    val topP: Float = 1.0f,
    val maxTokens: Int = 2048,
    val frequencyPenalty: Float = 0.0f,
    val presencePenalty: Float = 0.0f,
    val streaming: Boolean = true,
    val timeout: Int = 30,
    val retryCount: Int = 3,
    val systemPrompt: String? = null
)
