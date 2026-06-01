package com.naniak.githubapi.feature.profile.presentation

import androidx.lifecycle.SavedStateHandle
import app.cash.turbine.test
import com.naniak.githubapi.core.util.Result
import com.naniak.githubapi.feature.profile.domain.model.UserDetail
import com.naniak.githubapi.feature.profile.domain.usecase.GetUserProfileUseCase
import com.naniak.githubapi.feature.repo_detail.domain.model.Repository
import com.naniak.githubapi.feature.repo_detail.domain.usecase.GetUserReposUseCase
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
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test

@OptIn(ExperimentalCoroutinesApi::class)
class ProfileViewModelTest {

    private val testDispatcher = StandardTestDispatcher()
    private lateinit var getUserProfileUseCase: GetUserProfileUseCase
    private lateinit var getUserReposUseCase: GetUserReposUseCase
    private lateinit var savedStateHandle: SavedStateHandle

    private val testUser = UserDetail(
        id = 1, login = "testuser", avatarUrl = "avatar", htmlUrl = "html",
        name = "Test", bio = "Bio", location = "City", company = "Corp",
        blog = "blog", publicRepos = 5, followers = 10, following = 3,
        createdAt = "2020-01-01"
    )

    @BeforeEach
    fun setup() {
        Dispatchers.setMain(testDispatcher)
        getUserProfileUseCase = mockk()
        getUserReposUseCase = mockk()
        savedStateHandle = SavedStateHandle(mapOf("username" to "testuser"))
    }

    @AfterEach
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `initial state should be Loading`() = runTest {
        every { getUserProfileUseCase("testuser") } returns flowOf(Result.Loading)
        every { getUserReposUseCase("testuser") } returns flowOf(Result.Loading)

        val viewModel = ProfileViewModel(savedStateHandle, getUserProfileUseCase, getUserReposUseCase)

        viewModel.uiState.test {
            assertEquals(ProfileUiState.Loading, awaitItem())
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `successful profile load should emit Success`() = runTest {
        every { getUserProfileUseCase("testuser") } returns flowOf(
            Result.Success(testUser)
        )
        every { getUserReposUseCase("testuser") } returns flowOf(
            Result.Success(emptyList())
        )

        val viewModel = ProfileViewModel(savedStateHandle, getUserProfileUseCase, getUserReposUseCase)
        testDispatcher.scheduler.advanceUntilIdle()

        val state = viewModel.uiState.value
        assertTrue(state is ProfileUiState.Success)
        assertEquals(testUser, (state as ProfileUiState.Success).user)
    }

    @Test
    fun `error should emit Error state`() = runTest {
        every { getUserProfileUseCase("testuser") } returns flowOf(
            Result.Error(RuntimeException("fail"), "Network error")
        )
        every { getUserReposUseCase("testuser") } returns flowOf(Result.Loading)

        val viewModel = ProfileViewModel(savedStateHandle, getUserProfileUseCase, getUserReposUseCase)
        testDispatcher.scheduler.advanceUntilIdle()

        val state = viewModel.uiState.value
        assertTrue(state is ProfileUiState.Error)
        assertEquals("Network error", (state as ProfileUiState.Error).message)
    }
}
