package com.newsapp.network.model

import kotlinx.serialization.Serializable

@Serializable
data class NewsApiSource (
    val id: String = "",
    val name: String
)