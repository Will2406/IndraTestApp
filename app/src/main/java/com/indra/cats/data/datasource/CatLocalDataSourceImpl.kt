package com.indra.cats.data.datasource

import com.indra.cats.data.model.CatImage
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject
import javax.inject.Singleton


interface CatLocalDataSource {
    fun getCachedImagesFlow(): Flow<List<CatImage>>
    fun getCachedImages(): List<CatImage>
    fun saveImages(images: List<CatImage>)
    fun clearCache()
}

@Singleton
class CatLocalDataSourceImpl @Inject constructor() : CatLocalDataSource {
    private val _cachedImages = MutableStateFlow<List<CatImage>>(emptyList())
    
    override fun getCachedImagesFlow(): Flow<List<CatImage>> = _cachedImages.asStateFlow()
    
    override fun getCachedImages(): List<CatImage> = _cachedImages.value
    
    override fun saveImages(images: List<CatImage>) {
        _cachedImages.value = images
    }
    
    override fun clearCache() {
        _cachedImages.value = emptyList()
    }
}
