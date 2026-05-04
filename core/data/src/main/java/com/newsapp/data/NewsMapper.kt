package com.newsapp.data

import com.newsapp.data.local.entities.NewsEntity
import com.newsapp.model.GoodNewsItem
import com.newsapp.model.NewsCategory

fun NewsEntity.asExternalModel() = GoodNewsItem(
    id = id,
    title = title,
    summary = summary,
    url = url,
    imageUrl = imageUrl,
    publishingDate = publishedDate,
    positivityScore = positivityScore,
    category = NewsCategory.valueOf(category)
)