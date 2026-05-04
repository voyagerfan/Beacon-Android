package com.newsapp.model

data class GoodNewsItem(
    val id: String,
    val title: String,
    val summary: String,
    val content: String? = null,
    val url: String,
    val imageUrl: String,
    val author: String? = null,
    val publishingDate: Long,
    val positivityScore: Int,
    val category: NewsCategory? = null
)

enum class NewsCategory {
    SCIENCE,
    HUMANITY,
    ENVIRONMENT,
    INNOVATION,
    COMMUNITY
}
