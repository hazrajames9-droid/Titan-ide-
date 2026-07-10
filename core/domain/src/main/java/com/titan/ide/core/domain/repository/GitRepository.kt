package com.titan.ide.core.domain.repository

interface GitRepository {
    suspend fun clone(url: String, destination: String)
    suspend fun pull(path: String)
    suspend fun push(path: String)
    suspend fun commit(path: String, message: String)
    suspend fun getStatus(path: String): String
}
