package com.indra.cats.feature.detail

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil.compose.AsyncImage
import com.indra.cats.domain.model.CatDetail
import com.indra.cats.ui.components.ErrorState
import com.indra.cats.ui.components.LoadingState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailScreen(
    catId: String,
    onBackClick: () -> Unit,
    viewModel: DetailViewModel = hiltViewModel()
) {
    val viewState by viewModel.viewState.collectAsStateWithLifecycle()
    
    LaunchedEffect(catId) {
        viewModel.getCatDetail(catId)
    }
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Detalle del Gato") },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Volver"
                        )
                    }
                }
            )
        }
    ) { paddingValues ->
        DetailContent(
            viewState = viewState,
            onRetry = { viewModel.getCatDetail(catId) },
            modifier = Modifier.padding(paddingValues)
        )
    }
}

@Composable
private fun DetailContent(
    viewState: DetailViewState,
    onRetry: () -> Unit,
    modifier: Modifier = Modifier
) {
    when {
        viewState.isLoading -> {
            LoadingState(modifier = modifier)
        }
        
        viewState.isError -> {
            ErrorState(
                message = viewState.errorMessage,
                onRetry = onRetry,
                modifier = modifier
            )
        }
        
        viewState.catDetail != null -> {
            DetailSuccessState(
                catDetail = viewState.catDetail,
                modifier = modifier
            )
        }
    }
}

@Composable
private fun DetailSuccessState(
    catDetail: CatDetail,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        AsyncImage(
            model = catDetail.imageUrl,
            contentDescription = "Imagen del gato",
            modifier = Modifier
                .fillMaxWidth()
                .height(300.dp),
            contentScale = ContentScale.Crop
        )
        
        catDetail.breed?.let { breed ->
            Card(
                modifier = Modifier.fillMaxWidth(),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = breed.name,
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.Bold
                    )
                    
                    if (breed.description.isNotEmpty()) {
                        Text(
                            text = breed.description,
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                    
                    if (breed.origin.isNotEmpty()) {
                        DetailRow(label = "Origen", value = breed.origin)
                    }
                    
                    if (breed.temperament.isNotEmpty()) {
                        DetailRow(label = "Temperamento", value = breed.temperament)
                    }
                    
                    if (breed.lifeSpan.isNotEmpty()) {
                        DetailRow(label = "Esperanza de vida", value = "${breed.lifeSpan} años")
                    }
                }
            }
        }
    }
}

@Composable
private fun DetailRow(
    label: String,
    value: String
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = "$label:",
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.Medium
        )
        Text(
            text = value,
            style = MaterialTheme.typography.bodyMedium
        )
    }
}
