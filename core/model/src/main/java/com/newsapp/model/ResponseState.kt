package com.newsapp.model

sealed interface ResponseState <out T> {
    data class Success<T>(val data: T) : ResponseState<T>
    data class Error(val error: Throwable) : ResponseState<Nothing>
    object Loading : ResponseState<Nothing>
    object Empty : ResponseState<Nothing>
}