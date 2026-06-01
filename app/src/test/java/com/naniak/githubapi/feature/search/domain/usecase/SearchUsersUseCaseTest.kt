package com.naniak.githubapi.feature.search.domain.usecase

import androidx.paging.PagingData
import com.naniak.githubapi.feature.search.domain.model.User
import com.naniak.githubapi.feature.search.domain.repository.SearchRepository
import io.mockk.every
import io.mockk.mockk
import io.mockk.verify
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import org.junit.jupiter.api.Assertions.assertThrows
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test

class SearchUsersUseCaseTest {

    private lateinit var repository: SearchRepository
    private lateinit var useCase: SearchUsersUseCase

    @BeforeEach
    fun setup() {
        repository = mockk()
        useCase = SearchUsersUseCase(repository)
    }

    @Test
    fun `invoke with valid query should call repository`() = runTest {
        val pagingData = PagingData.from(listOf(
            User(1, "user1", "avatar1", "html1", "User")
        ))
        every { repository.searchUsers("test") } returns flowOf(pagingData)

        useCase("test")

        verify { repository.searchUsers("test") }
    }

    @Test
    fun `invoke with blank query should throw exception`() {
        assertThrows(IllegalArgumentException::class.java) {
            useCase("")
        }
    }

    @Test
    fun `invoke should trim query`() = runTest {
        val pagingData = PagingData.from(emptyList<User>())
        every { repository.searchUsers("test") } returns flowOf(pagingData)

        useCase("  test  ")

        verify { repository.searchUsers("test") }
    }
}
