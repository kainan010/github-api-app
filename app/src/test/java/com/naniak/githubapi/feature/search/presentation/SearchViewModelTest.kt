package com.naniak.githubapi.feature.search.presentation

import androidx.paging.PagingData
import app.cash.turbine.test
import com.naniak.githubapi.feature.search.domain.model.User
import com.naniak.githubapi.feature.search.domain.usecase.SearchUsersUseCase
import io.mockk.every
import io.mockk.mockk
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.jupiter.api.AfterEach
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test

@OptIn(ExperimentalCoroutinesApi::class)
class SearchViewModelTest {

    private val testDispatcher = StandardTestDispatcher()
    private lateinit var searchUsersUseCase: SearchUsersUseCase
    private lateinit var viewModel: SearchViewModel

    @BeforeEach
    fun setup() {
        Dispatchers.setMain(testDispatcher)
        searchUsersUseCase = mockk()
    }

    @AfterEach
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `initial state should be Idle`() = runTest {
        viewModel = SearchViewModel(searchUsersUseCase)
        viewModel.uiState.test {
            assertEquals(SearchUiState.Idle, awaitItem())
        }
    }

    @Test
    fun `query change should update query state`() = runTest {
        viewModel = SearchViewModel(searchUsersUseCase)
        viewModel.onEvent(SearchEvent.OnQueryChange("test"))
        assertEquals("test", viewModel.query.value)
    }

    @Test
    fun `clear query should reset to Idle`() = runTest {
        viewModel = SearchViewModel(searchUsersUseCase)
        viewModel.onEvent(SearchEvent.OnQueryChange("test"))
        viewModel.onEvent(SearchEvent.OnClearQuery)

        assertEquals("", viewModel.query.value)
        assertEquals(SearchUiState.Idle, viewModel.uiState.value)
    }

    @Test
    fun `empty query should set state to Idle`() = runTest {
        viewModel = SearchViewModel(searchUsersUseCase)
        viewModel.onEvent(SearchEvent.OnQueryChange("test"))
        viewModel.onEvent(SearchEvent.OnQueryChange(""))

        assertEquals(SearchUiState.Idle, viewModel.uiState.value)
    }
}
