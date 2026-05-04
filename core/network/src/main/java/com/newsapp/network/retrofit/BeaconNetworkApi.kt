package com.newsapp.network.retrofit

import com.newsapp.model.GoodNewsItem
import com.newsapp.network.model.NewsApiArticle
import com.newsapp.network.model.NewsApiResource
import retrofit2.http.GET

interface BeaconNetworkApi {
    @GET("everything")
    suspend fun getEverything(): NewsApiResource

    @GET("everything")
    suspend fun getArticleList(): List<NewsApiArticle>
}