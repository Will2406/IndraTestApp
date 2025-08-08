package com.indra.cats.domain.usecase

import com.indra.cats.network.Result
import com.indra.cats.domain.mapper.toDomain
import com.indra.cats.domain.model.Cat
import com.indra.cats.domain.repository.CatRepository
import com.indra.cats.domain.usecase.base.UseCase
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

data class GetCatsListParams(
    val limit: Int = 10,
    val forceRefresh: Boolean = false
)

class GetCatsListUseCase @Inject constructor(
    private val repository: CatRepository
) : UseCase<GetCatsListParams, Result<List<Cat>>>() {
    
    override operator fun invoke(params: GetCatsListParams): Flow<Result<List<Cat>>> {
        return repository.getCatImages(params.limit, params.forceRefresh)
            .map { result ->
                when (result) {
                    is Result.Success -> Result.Success(result.data.toDomain())
                    is Result.Error -> Result.Error(result.exception)
                }
            }
    }
}

