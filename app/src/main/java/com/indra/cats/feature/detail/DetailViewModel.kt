package com.indra.cats.feature.detail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.indra.cats.domain.usecase.GetCatDetailParams
import com.indra.cats.domain.usecase.GetCatDetailUseCase
import com.indra.cats.network.Result
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DetailViewModel @Inject constructor(
    private val getCatDetailUseCase: GetCatDetailUseCase
) : ViewModel() {
    
    private val _viewState = MutableStateFlow(DetailViewState())
    val viewState: StateFlow<DetailViewState> = _viewState.asStateFlow()
    
    fun getCatDetail(catId: String) {
        viewModelScope.launch {
            _viewState.value = _viewState.value.copy(isLoading = true)
            
            getCatDetailUseCase(GetCatDetailParams(catId))
                .collect { result ->
                    when (result) {
                        is Result.Success -> {
                            _viewState.value = DetailViewState(
                                catDetail = result.data,
                                isLoading = false,
                                isError = false,
                                errorMessage = ""
                            )
                        }
                        is Result.Error -> {
                            _viewState.value = DetailViewState(
                                catDetail = null,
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
