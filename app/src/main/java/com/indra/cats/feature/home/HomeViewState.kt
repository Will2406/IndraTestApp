package com.indra.cats.feature.home

import com.indra.cats.domain.model.Cat

data class HomeViewState(
    val cats: List<Cat> = emptyList(),
    val isLoading: Boolean = false,
    val isError: Boolean = false,
    val errorMessage: String = ""
)
