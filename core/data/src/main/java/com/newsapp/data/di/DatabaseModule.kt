package com.newsapp.data.di

import android.content.Context
import androidx.room.Room
import com.newsapp.data.local.BeaconDB
import com.newsapp.data.local.dao.NewsDao
import com.newsapp.data.respository.NewsRepository
import com.newsapp.data.respository.OfflineFirstNewsRepository
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideBeaconDatabase(@ApplicationContext context: Context): BeaconDB {
        return Room.databaseBuilder(
                context,
                BeaconDB::class.java,
                "beacon_database"
            ).fallbackToDestructiveMigration(false)
            .build()
    }

    @Provides
    fun provideNewsDao(database: BeaconDB): NewsDao {
        return database.newsDao()
    }
}

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindNewsRepository(
        impl: OfflineFirstNewsRepository
    ): NewsRepository
}