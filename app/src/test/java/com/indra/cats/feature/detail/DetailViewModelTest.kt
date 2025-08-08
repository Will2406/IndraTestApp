package com.indra.cats.feature.detail

import androidx.arch.core.executor.testing.InstantTaskExecutorRule
import app.cash.turbine.test
import com.indra.cats.domain.model.CatBreed
import com.indra.cats.domain.model.CatDetail
import com.indra.cats.domain.usecase.GetCatDetailUseCase
import com.indra.cats.network.Result
import io.mockk.coEvery
import io.mockk.mockk
import junit.framework.TestCase.assertEquals
import junit.framework.TestCase.assertFalse
import junit.framework.TestCase.assertNotNull
import junit.framework.TestCase.assertNull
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
class DetailViewModelTest {

    @get:Rule
    val instantTaskExecutorRule = InstantTaskExecutorRule()

    private val getCatDetailUseCase: GetCatDetailUseCase = mockk()
    private lateinit var viewModel: DetailViewModel

    private val testDispatcher = StandardTestDispatcher()

    @Before
    fun setup() {
        Dispatchers.setMain(testDispatcher)
        viewModel = DetailViewModel(getCatDetailUseCase)
    }

    @Test
    fun `getCatDetail should emit loading then success when use case returns success`() = runTest(testDispatcher) {
        val catId = "test_cat_id"
        val mockBreed = CatBreed(
            name = "Persian",
            temperament = "Calm, Gentle",
            origin = "Iran",
            description = "Beautiful long-haired cat",
            lifeSpan = "12-17"
        )
        val mockCatDetail = CatDetail(
            id = catId,
            imageUrl = "https://example.com/cat.jpg",
            aspectRatio = 1.2f,
            breed = mockBreed
        )
        val successResult = Result.Success(mockCatDetail)
        
        coEvery { getCatDetailUseCase(any()) } returns flowOf(successResult)

        viewModel.viewState.test {
            val initialState = awaitItem()
            assertFalse(initialState.isLoading)
            assertFalse(initialState.isError)
            assertNull(initialState.catDetail)

            viewModel.getCatDetail(catId)

            val loadingState = awaitItem()
            assertTrue(loadingState.isLoading)
            assertFalse(loadingState.isError)
            assertNull(loadingState.catDetail)

            advanceUntilIdle()

            val successState = awaitItem()
            assertFalse(successState.isLoading)
            assertFalse(successState.isError)
            assertNotNull(successState.catDetail)
            assertEquals(mockCatDetail, successState.catDetail)
            assertEquals("", successState.errorMessage)
        }
    }

}
