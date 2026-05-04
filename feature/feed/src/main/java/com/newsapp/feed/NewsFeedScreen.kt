package com.newsapp.feed

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil3.ImageLoader
import coil3.compose.AsyncImage
import coil3.request.ImageRequest
import coil3.request.crossfade
import com.newsapp.model.GoodNewsItem
import com.newsapp.model.ResponseState


@Composable
fun NewsFeedScreen(
    viewModel: NewsFeedViewModel
) {
    val responseState by viewModel.uiLatestNews.collectAsStateWithLifecycle()

    NewsFeedScreen(
        responseState = responseState,
        imageLoader = viewModel.imageLoader
    )
}

@Composable
internal fun NewsFeedScreen(
    responseState: ResponseState<List<GoodNewsItem>>,
    imageLoader: ImageLoader
) {
    Scaffold(
        topBar = { TopBar() },
        bottomBar = { BottomBar() },

    ) { innerPadding ->

        when(responseState) {
            is ResponseState.Loading -> {
                CircularProgressIndicator(
                    modifier = Modifier.width(64.dp),
                )
            }
            is ResponseState.Error -> {
                //TODO:
            }
            is ResponseState.Empty -> {
                //TODO:
            }
            is ResponseState.Success -> {

                ScrollableNewsCards(
                    newsList = responseState.data,
                    scaffoldPadding = innerPadding,
                    newsCard = { goodNewsItem ->
                        NewsCard(
                            title = goodNewsItem.title,
                            description = goodNewsItem.summary,
                            imageUrl = goodNewsItem.imageUrl,
                            imageLoader = imageLoader
                        )
                    }
                )
            }
        }
    }
}


@Composable
fun TopBar() {
    Row() {

    }
}

@Composable
fun BottomBar() {
    Row() {

    }
}

@Composable
fun ScrollableNewsCards(
    newsList: List<GoodNewsItem>,
    scaffoldPadding: PaddingValues,
    newsCard: @Composable (GoodNewsItem) -> Unit
) {
    LazyColumn(
        contentPadding = scaffoldPadding
    ) {
        items(
            items = newsList,
            key = { newsItem ->
                newsItem.id
            }
        ) { newsItem ->
            newsCard(newsItem)
        }
    }
}

@Composable
fun NewsCard(
    title: String,
    description: String,
    imageUrl: String,
    imageLoader: ImageLoader
) {

    Card() {
        Text(title)
        Text(description)
        AsyncImage(
            model = ImageRequest.Builder(LocalContext.current)
                .data(imageUrl)
                .crossfade(true)
                .build(),
            imageLoader = imageLoader,
            placeholder = painterResource(androidx.constraintlayout.widget.R.drawable.abc_text_select_handle_right_mtrl_light), // change this later
            contentDescription = stringResource(com.google.android.material.R.string.side_sheet_behavior), // change this later
            contentScale = ContentScale.Crop,
            modifier = Modifier.clip(RectangleShape),
        )
    }
}