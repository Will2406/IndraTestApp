package com.indra.cats.feature.detail

import com.indra.cats.domain.model.CatDetail

data class DetailViewState(
    val catDetail: CatDetail? = null,
    val isLoading: Boolean = false,
    val isError: Boolean = false,
    val errorMessage: String = ""
)
