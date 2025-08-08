package com.indra.cats.feature.home

import androidx.arch.core.executor.testing.InstantTaskExecutorRule
import app.cash.turbine.test
import com.indra.cats.domain.model.Cat
import com.indra.cats.domain.usecase.GetCatsListParams
import com.indra.cats.domain.usecase.GetCatsListUseCase
import com.indra.cats.network.Result
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import junit.framework.TestCase.assertEquals
import junit.framework.TestCase.assertFalse
import junit.framework.TestCase.assertTrue
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import kotlinx.coroutines.test.advanceUntilIdle
import org.junit.Before
import org.junit.Rule
import org.junit.Test


@OptIn(ExperimentalCoroutinesApi::class)
class HomeViewModelTest {

    @get:Rule
    val instantTaskExecutorRule = InstantTaskExecutorRule()

    private val getCatsListUseCase: GetCatsListUseCase = mockk()
    private lateinit var viewModel: HomeViewModel

    private val testDispatcher = StandardTestDispatcher()

    @Before
    fun setup() {
        Dispatchers.setMain(testDispatcher)
        viewModel = HomeViewModel(getCatsListUseCase)
    }

    @Test
    fun `getCats should emit loading then success when use case returns success`() = runTest(testDispatcher) {
        val mockCats = listOf(
            Cat(id = "1", imageUrl = "url1", aspectRatio = 1.0f),
            Cat(id = "2", imageUrl = "url2", aspectRatio = 1.5f)
        )
        val successResult = Result.Success(mockCats)
        
        coEvery { getCatsListUseCase(any()) } returns flowOf(successResult)

        viewModel.viewState.test {
            val initialState = awaitItem()
            assertFalse(initialState.isLoading)
            assertFalse(initialState.isError)
            assertTrue(initialState.cats.isEmpty())

            viewModel.getCats()

            val loadingState = awaitItem()
            assertTrue(loadingState.isLoading)
            assertFalse(loadingState.isError)
            assertTrue(loadingState.cats.isEmpty())

            advanceUntilIdle()

            val successState = awaitItem()
            assertFalse(successState.isLoading)
            assertFalse(successState.isError)
            assertEquals(mockCats, successState.cats)
            assertEquals("", successState.errorMessage)
        }

    }

}
