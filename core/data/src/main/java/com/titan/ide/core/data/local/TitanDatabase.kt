package com.titan.ide.core.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.titan.ide.core.data.local.dao.ProjectDao
import com.titan.ide.core.data.local.entity.ProjectEntity

import com.titan.ide.core.data.local.dao.AIProviderDao
import com.titan.ide.core.data.local.entity.AIProviderEntity

import com.titan.ide.core.data.local.dao.ChatDao
import com.titan.ide.core.data.local.entity.ChatMessageEntity

@Database(entities = [ProjectEntity::class, AIProviderEntity::class, ChatMessageEntity::class], version = 1)
abstract class TitanDatabase : RoomDatabase() {
    abstract val projectDao: ProjectDao
    abstract val aiProviderDao: AIProviderDao
    abstract val chatDao: ChatDao
}
