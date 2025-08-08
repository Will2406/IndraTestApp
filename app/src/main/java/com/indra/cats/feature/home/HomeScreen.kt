package com.indra.cats.feature.home

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.material3.pulltorefresh.rememberPullToRefreshState
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil.compose.AsyncImage
import com.indra.cats.domain.model.Cat
import com.indra.cats.ui.components.ErrorState
import com.indra.cats.ui.components.LoadingState


@Composable
fun HomeScreen(
    onCatClick: (String) -> Unit,
    viewModel: HomeViewModel = hiltViewModel()
) {
    val viewState by viewModel.viewState.collectAsStateWithLifecycle()
    
    LaunchedEffect(Unit) {
        viewModel.getCats()
    }
    
    HomeContent(
        viewState = viewState,
        onRefresh = { viewModel.getCats(forceRefresh = true) },
        onRetry = { viewModel.getCats() },
        onCatClick = onCatClick
    )
}

@Composable
private fun HomeContent(
    viewState: HomeViewState,
    onRefresh: () -> Unit,
    onRetry: () -> Unit,
    onCatClick: (String) -> Unit
) {
    when {
        viewState.isLoading && viewState.cats.isEmpty() -> {
            LoadingState()
        }
        
        viewState.isError && viewState.cats.isEmpty() -> {
            ErrorState(
                message = viewState.errorMessage,
                onRetry = onRetry
            )
        }
        
        else -> {
            CatsSuccessState(
                cats = viewState.cats,
                onRefresh = onRefresh,
                isRefreshing = viewState.isLoading,
                onCatClick = onCatClick
            )
        }
    }
}



@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun CatsSuccessState(
    cats: List<Cat>,
    onRefresh: () -> Unit,
    isRefreshing: Boolean,
    onCatClick: (String) -> Unit
) {
    val pullToRefreshState = rememberPullToRefreshState()
    
    PullToRefreshBox(
        isRefreshing = isRefreshing,
        onRefresh = onRefresh,
        state = pullToRefreshState,
        modifier = Modifier.fillMaxSize()
    ) {
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(
                items = cats,
                key = { cat -> cat.id }
            ) { cat ->
                CatItem(
                    cat = cat,
                    onClick = { onCatClick(cat.id) }
                )
            }
        }
    }
}

@Composable
private fun CatItem(
    cat: Cat,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        onClick = onClick,
        modifier = modifier
            .fillMaxWidth()
            .height(200.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        AsyncImage(
            model = cat.imageUrl,
            contentDescription = "Imagen de gato",
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )
    }
}
