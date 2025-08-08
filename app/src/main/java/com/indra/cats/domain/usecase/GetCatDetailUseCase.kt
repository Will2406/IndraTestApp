package com.indra.cats.domain.usecase

import com.indra.cats.domain.model.CatDetail
import com.indra.cats.domain.repository.CatRepository
import com.indra.cats.domain.usecase.base.UseCase
import com.indra.cats.network.Result
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

data class GetCatDetailParams(
    val catId: String
)

class GetCatDetailUseCase @Inject constructor(
    private val repository: CatRepository
) : UseCase<GetCatDetailParams, Result<CatDetail>>() {
    
    override operator fun invoke(params: GetCatDetailParams): Flow<Result<CatDetail>> {
        return repository.getCatDetail(params.catId)
    }
}
