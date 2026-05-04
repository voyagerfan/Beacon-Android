package com.newsapp.data.respository

import com.newsapp.model.GoodNewsItem
import kotlinx.coroutines.flow.Flow

interface NewsRepository {
    fun getNewsStream(): Flow<List<GoodNewsItem>>
    suspend fun refreshNews()
}