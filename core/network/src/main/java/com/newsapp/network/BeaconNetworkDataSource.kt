package com.newsapp.network

import com.newsapp.model.GoodNewsItem
import com.newsapp.network.model.NewsApiResource
import com.newsapp.network.retrofit.Result

interface BeaconNetworkDataSource {
    suspend fun getEverything(): Result<NewsApiResource>

    suspend fun getArticleList(): Result<List<GoodNewsItem>>
}