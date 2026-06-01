package com.naniak.githubapi.feature.profile.domain.usecase

import app.cash.turbine.test
import com.naniak.githubapi.core.util.Result
import com.naniak.githubapi.feature.profile.domain.model.UserDetail
import com.naniak.githubapi.feature.profile.domain.repository.ProfileRepository
import io.mockk.every
import io.mockk.mockk
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Assertions.assertThrows
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test

class GetUserProfileUseCaseTest {

    private lateinit var repository: ProfileRepository
    private lateinit var useCase: GetUserProfileUseCase

    private val testUser = UserDetail(
        id = 1,
        login = "testuser",
        avatarUrl = "https://avatar.url",
        htmlUrl = "https://github.com/testuser",
        name = "Test User",
        bio = "A test user",
        location = "Test City",
        company = "Test Corp",
        blog = "https://test.blog",
        publicRepos = 10,
        followers = 100,
        following = 50,
        createdAt = "2020-01-01"
    )

    @BeforeEach
    fun setup() {
        repository = mockk()
        useCase = GetUserProfileUseCase(repository)
    }

    @Test
    fun `invoke with valid username should return profile`() = runTest {
        every { repository.getUserProfile("testuser") } returns flowOf(
            Result.Loading,
            Result.Success(testUser)
        )

        useCase("testuser").test {
            assertEquals(Result.Loading, awaitItem())
            val result = awaitItem()
            assertTrue(result is Result.Success)
            assertEquals(testUser, (result as Result.Success).data)
            awaitComplete()
        }
    }

    @Test
    fun `invoke with blank username should throw exception`() {
        assertThrows(IllegalArgumentException::class.java) {
            useCase("")
        }
    }

    @Test
    fun `invoke should handle error result`() = runTest {
        val exception = RuntimeException("Network error")
        every { repository.getUserProfile("testuser") } returns flowOf(
            Result.Loading,
            Result.Error(exception, "Network error")
        )

        useCase("testuser").test {
            assertEquals(Result.Loading, awaitItem())
            val result = awaitItem()
            assertTrue(result is Result.Error)
            assertEquals("Network error", (result as Result.Error).message)
            awaitComplete()
        }
    }
}
