package com.indra.cats.data.datasource

import com.indra.cats.data.model.CatImage
import com.indra.cats.data.model.CatDetail
import com.indra.cats.network.Result
import com.indra.cats.network.CatApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

interface CatRemoteDataSource {
    fun getCatImages(limit: Int = 10): Flow<Result<List<CatImage>>>
    fun getCatDetail(id: String): Flow<Result<CatDetail>>
}

class CatRemoteDataSourceImpl @Inject constructor(
    private val catApi: CatApi
) : CatRemoteDataSource {
    override fun getCatImages(limit: Int): Flow<Result<List<CatImage>>> = flow {
        try {
            val images = catApi.getCatImages(limit)
            emit(Result.Success(images))
        } catch (e: Exception) {
            emit(Result.Error(e))
        }
    }
    
    override fun getCatDetail(id: String): Flow<Result<CatDetail>> = flow {
        try {
            val catDetail = catApi.getCatDetail(id)
            emit(Result.Success(catDetail))
        } catch (e: Exception) {
            emit(Result.Error(e))
        }
    }
}
