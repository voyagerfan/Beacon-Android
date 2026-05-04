package com.newsapp.feed

import androidx.compose.runtime.staticCompositionLocalOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import coil3.ImageLoader
import com.newsapp.data.respository.NewsRepository
import com.newsapp.model.GoodNewsItem
import com.newsapp.model.ResponseState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

import javax.inject.Inject

@HiltViewModel
class NewsFeedViewModel @Inject constructor(
    private val newsRepo: NewsRepository,
    private val _imageLoader: ImageLoader
): ViewModel() {

    val imageLoader get() = _imageLoader

    private val _uiLatestNews: StateFlow<ResponseState<List<GoodNewsItem>>> = newsRepo.getNewsStream()
        .map { newsList ->
            if (newsList.isEmpty()) {
                ResponseState.Empty
            } else {
                ResponseState.Success(newsList)
            }
        }
        .catch { throwable ->  emit(ResponseState.Error(error = throwable)) }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = ResponseState.Loading
        )
    val uiLatestNews = _uiLatestNews

}