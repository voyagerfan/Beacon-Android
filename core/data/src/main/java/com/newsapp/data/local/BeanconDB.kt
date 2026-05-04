package com.newsapp.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.newsapp.data.local.dao.NewsDao
import com.newsapp.data.local.entities.NewsEntity

@Database(
    entities = [NewsEntity::class],
    version = 1,
    exportSchema = false
)

abstract class BeaconDB: RoomDatabase() {
    abstract fun newsDao(): NewsDao
}