package com.newsapp.network.retrofit

import com.newsapp.model.GoodNewsItem
import com.newsapp.network.BeaconNetworkDataSource
import com.newsapp.network.asExternalModel
import com.newsapp.network.model.NewsApiResource
import java.security.MessageDigest
import javax.inject.Inject

class RetrofitBeaconNetwork @Inject constructor(
    val networkApi: BeaconNetworkApi,
    val messageDigest: MessageDigest
): BeaconNetworkDataSource {

    override suspend fun getEverything(): Result<NewsApiResource> {
        return Result.Success(networkApi.getEverything())
    }

    override suspend fun getArticleList(): Result<List<GoodNewsItem>> {

        return try {
            val articleList = networkApi.getArticleList().map { entities ->
                entities.asExternalModel(messageDigest)
            }
            Result.Success(articleList)
        } catch (e: Exception) {
            Result.Error(e)
        }
    }
}

sealed interface Result<out T> {
    data class Success<T>(val data: T) : Result<T>
    data class Error<T>(val error: Throwable?): Result<T>
    data object Loading: Result<Nothing>
}