package com.newsapp.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.io.Serial

@Entity(tableName = "news_stories")
data class NewsEntity(
    @PrimaryKey val id: String,
    val title: String,
    val summary: String,
    val url: String,
    val imageUrl: String,
    val publishedDate: Long,
    val positivityScore: Int,
    val category: String,
    val cachedAt: Long = System.currentTimeMillis()
)