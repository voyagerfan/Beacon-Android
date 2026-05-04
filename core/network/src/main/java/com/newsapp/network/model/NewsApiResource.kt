package com.newsapp.network.model

import kotlinx.serialization.Serializable

@Serializable
data class NewsApiResource(
    val status: String,
    val totalResults: Int,
    val articles: List<NewsApiArticle>
)