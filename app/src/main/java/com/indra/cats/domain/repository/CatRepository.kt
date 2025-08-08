package com.indra.cats.domain.repository

import com.indra.cats.data.model.CatImage
import com.indra.cats.network.Result
import com.indra.cats.domain.model.CatDetail
import kotlinx.coroutines.flow.Flow

interface CatRepository {
    fun getCatImages(limit: Int = 10, forceRefresh: Boolean = false): Flow<Result<List<CatImage>>>
    fun getCachedImagesFlow(): Flow<Result<List<CatImage>>>
    fun refreshCatImages(limit: Int = 10): Flow<Result<List<CatImage>>>
    fun getCatDetail(id: String): Flow<Result<CatDetail>>
    fun clearCache()
}

