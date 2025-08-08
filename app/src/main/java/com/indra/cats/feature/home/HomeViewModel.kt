package com.indra.cats.feature.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.indra.cats.domain.usecase.GetCatsListParams
import com.indra.cats.domain.usecase.GetCatsListUseCase
import com.indra.cats.network.Result
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val getCatsListUseCase: GetCatsListUseCase
) : ViewModel() {
    
    private val _viewState = MutableStateFlow(HomeViewState())
    val viewState: StateFlow<HomeViewState> = _viewState.asStateFlow()
    
    fun getCats(limit: Int = 10, forceRefresh: Boolean = false) {
        viewModelScope.launch {
            _viewState.value = _viewState.value.copy(isLoading = true)
            
            getCatsListUseCase(GetCatsListParams(limit, forceRefresh))
                .collect { result ->
                    when (result) {
                        is Result.Success -> {
                            _viewState.value = HomeViewState(
                                cats = result.data,
                                isLoading = false,
                                isError = false,
                                errorMessage = ""
                            )
                        }
                        is Result.Error -> {
                            _viewState.value = HomeViewState(
                                cats = emptyList(),
                                isLoading = false,
                                isError = true,
                                errorMessage = result.exception.message ?: "Unknown error"
                            )
                        }
                    }
                }
        }
    }
}
