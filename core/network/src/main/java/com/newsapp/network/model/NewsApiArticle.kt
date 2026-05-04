package com.newsapp.network.model

import kotlinx.serialization.Serializable

@Serializable
data class NewsApiArticle(
    val source: NewsApiSource,
    val author: String,
    val title: String,
    val description: String,
    val url: String,
    val urlToImage: String,
    val publishedAt: String,
    val content: String
)
