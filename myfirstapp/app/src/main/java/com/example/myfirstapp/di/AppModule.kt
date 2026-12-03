package com.example.myfirstapp.di

import android.content.Context
import androidx.room.Room
import com.example.myfirstapp.data.applist.AppListRepositoryImpl
import com.example.myfirstapp.data.appdetails.AppDetailsRepositoryImpl
import com.example.myfirstapp.data.local.AppDatabase
import com.example.myfirstapp.data.local.AppDetailsDao
import com.example.myfirstapp.domain.appdetails.AppDetailsRepository
import dagger.Provides
import com.example.myfirstapp.domain.applist.AppListRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class AppModule {

    @Binds
    @Singleton
    abstract fun bindAppListRepository(
        impl: AppListRepositoryImpl
    ): AppListRepository

    @Binds
    @Singleton
    abstract fun bindAppDetailsRepository(
        impl: AppDetailsRepositoryImpl
    ): AppDetailsRepository
}

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {
    @Provides
    @Singleton
    fun provideAppDatabase(@dagger.hilt.android.qualifiers.ApplicationContext context: Context): AppDatabase =
        Room.databaseBuilder(context, AppDatabase::class.java, "apps_database").build()

    @Provides
    fun provideAppDetailsDao(database: AppDatabase): AppDetailsDao = database.appDetailsDao()
}