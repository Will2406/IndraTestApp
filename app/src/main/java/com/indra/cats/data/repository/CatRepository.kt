package com.indra.cats.data.repository

import com.indra.cats.data.model.CatImage
import com.indra.cats.network.Result
import com.indra.cats.data.datasource.CatLocalDataSource
import com.indra.cats.data.datasource.CatRemoteDataSource
import com.indra.cats.domain.mapper.toDomain
import com.indra.cats.domain.model.CatDetail
import com.indra.cats.domain.repository.CatRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class CatRepositoryImpl @Inject constructor(
    private val remoteDataSource: CatRemoteDataSource,
    private val localDataSource: CatLocalDataSource
) : CatRepository {

    override fun getCatImages(limit: Int, forceRefresh: Boolean): Flow<Result<List<CatImage>>> = flow {
        if (!forceRefresh) {
            val cachedImages = localDataSource.getCachedImages()
            if (cachedImages.isNotEmpty()) {
                emit(Result.Success(cachedImages))
                return@flow
            }
        }

        remoteDataSource.getCatImages(limit).collect { result ->
            when (result) {
                is Result.Success -> {
                    localDataSource.saveImages(result.data)
                    emit(Result.Success(result.data))
                }

                is Result.Error -> {
                    emit(Result.Error(result.exception))
                }
            }
        }
    }

    override fun getCachedImagesFlow(): Flow<Result<List<CatImage>>> {
        return localDataSource.getCachedImagesFlow().map { images ->
            if (images.isEmpty()) {
                Result.Error(Exception("No cached images available"))
            } else {
                Result.Success(images)
            }
        }
    }

    override fun refreshCatImages(limit: Int): Flow<Result<List<CatImage>>> = flow {
        remoteDataSource.getCatImages(limit).collect { result ->
            when (result) {
                is Result.Success -> {
                    localDataSource.saveImages(result.data)
                    emit(Result.Success(result.data))
                }

                is Result.Error -> {
                    emit(Result.Error(result.exception))
                }
            }
        }
    }

    override fun getCatDetail(id: String): Flow<Result<CatDetail>> = flow {
        remoteDataSource.getCatDetail(id).collect { result ->
            when (result) {
                is Result.Success -> {
                    emit(Result.Success(result.data.toDomain()))
                }
                is Result.Error -> {
                    emit(Result.Error(result.exception))
                }
            }
        }
    }

    override fun clearCache() {
        localDataSource.clearCache()
    }
}
