package com.newsapp.data.respository

import com.newsapp.data.asExternalModel
import com.newsapp.data.local.dao.NewsDao
import com.newsapp.model.GoodNewsItem
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class OfflineFirstNewsRepository @Inject constructor(val newsDao: NewsDao): NewsRepository {
    override fun getNewsStream(): Flow<List<GoodNewsItem>> {
       return newsDao.getNewsStories().map { entities ->
            entities.map { it.asExternalModel() }
        }
    }

    override suspend fun refreshNews() {
        TODO("Not yet implemented")
    }
}