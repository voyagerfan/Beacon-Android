package com.newsapp.network

import com.newsapp.model.GoodNewsItem
import com.newsapp.network.model.NewsApiArticle
import java.time.Instant
import java.security.MessageDigest

fun NewsApiArticle.asExternalModel(md: MessageDigest) = GoodNewsItem(
    id = url.toHash(md = md),
    title = title,
    summary = content,
    url = url,
    imageUrl = urlToImage,
    publishingDate = Instant.parse(publishedAt).toEpochMilli(),
    positivityScore = 100, //TODO: Add utility function for this
    category = null
)

fun String.toHash(md: MessageDigest): String {
    return md
        .digest(this.toByteArray())
        .joinToString("") { "%02x".format(it) }
}