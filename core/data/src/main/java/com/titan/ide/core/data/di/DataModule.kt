package com.titan.ide.core.data.di

import android.content.Context
import androidx.room.Room
import com.titan.ide.core.data.local.TitanDatabase
import com.titan.ide.core.data.local.dao.ProjectDao
import com.titan.ide.core.data.repository.ProjectRepositoryImpl
import com.titan.ide.core.domain.repository.ProjectRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

import androidx.datastore.preferences.preferencesDataStore
import com.titan.ide.core.data.local.dao.AIProviderDao
import com.titan.ide.core.domain.repository.AIRepository
import com.titan.ide.core.data.repository.AIRepositoryImpl

private val Context.dataStore by preferencesDataStore(name = "settings")

import com.titan.ide.core.domain.service.BuildService
import com.titan.ide.core.data.service.BuildServiceImpl

import com.titan.ide.core.data.remote.AIApi
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType

@Module
@InstallIn(SingletonComponent::class)
object DataModule {

    @Provides
    @Singleton
    fun provideJson(): Json = Json { ignoreUnknownKeys = true }

    @Provides
    @Singleton
    fun provideAIApi(json: Json): AIApi {
        val logging = HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
        }
        val client = OkHttpClient.Builder()
            .addInterceptor(logging)
            .build()

        return Retrofit.Builder()
            .baseUrl("https://api.openai.com/v1/") // Default placeholder
            .client(client)
            .addConverterFactory(json.asConverterFactory("application/json".toMediaType()))
            .build()
            .create(AIApi::class.java)
    }

    @Provides
    @Singleton
    fun provideBuildService(): BuildService = BuildServiceImpl()

    @Provides
    @Singleton
    fun provideDataStore(@ApplicationContext context: Context): DataStore<Preferences> = context.dataStore

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): TitanDatabase {
        return Room.databaseBuilder(
            context,
            TitanDatabase::class.java,
            "titan_db"
        ).build()
    }

    @Provides
    fun provideProjectDao(db: TitanDatabase): ProjectDao = db.projectDao

    @Provides
    fun provideAIProviderDao(db: TitanDatabase): AIProviderDao = db.aiProviderDao

    @Provides
    fun provideChatDao(db: TitanDatabase): ChatDao = db.chatDao

    @Provides
    @Singleton
    fun provideProjectRepository(dao: ProjectDao): ProjectRepository {
        return ProjectRepositoryImpl(dao)
    }

    @Provides
    @Singleton
    fun provideGitRepository(): GitRepository {
        return GitRepositoryImpl()
    }
}
