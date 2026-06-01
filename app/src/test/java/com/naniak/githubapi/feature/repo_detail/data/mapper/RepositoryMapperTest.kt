package com.naniak.githubapi.feature.repo_detail.data.mapper

import com.naniak.githubapi.core.database.entity.RepositoryEntity
import com.naniak.githubapi.feature.repo_detail.data.dto.OwnerDto
import com.naniak.githubapi.feature.repo_detail.data.dto.RepositoryDto
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Assertions.assertNull
import org.junit.jupiter.api.Test

class RepositoryMapperTest {

    private val testDto = RepositoryDto(
        id = 1,
        name = "test-repo",
        fullName = "user/test-repo",
        description = "A test repository",
        owner = OwnerDto(login = "user", avatarUrl = "avatar"),
        htmlUrl = "https://github.com/user/test-repo",
        language = "Kotlin",
        stargazersCount = 100,
        forksCount = 25,
        watchersCount = 50,
        isPrivate = false,
        isFork = false,
        createdAt = "2020-01-01",
        updatedAt = "2024-01-01"
    )

    @Test
    fun `RepositoryDto toDomain should map all fields`() {
        val result = testDto.toDomain()

        assertEquals(1, result.id)
        assertEquals("test-repo", result.name)
        assertEquals("user/test-repo", result.fullName)
        assertEquals("A test repository", result.description)
        assertEquals("user", result.ownerLogin)
        assertEquals("Kotlin", result.language)
        assertEquals(100, result.stargazersCount)
        assertEquals(25, result.forksCount)
        assertEquals(50, result.watchersCount)
        assertFalse(result.isPrivate)
        assertFalse(result.isFork)
    }

    @Test
    fun `RepositoryDto toEntity should map all fields`() {
        val result = testDto.toEntity()

        assertEquals(1, result.id)
        assertEquals("test-repo", result.name)
        assertEquals("user", result.ownerLogin)
        assertEquals("Kotlin", result.language)
        assertEquals(100, result.stargazersCount)
    }

    @Test
    fun `RepositoryEntity toDomain should map all fields`() {
        val entity = RepositoryEntity(
            id = 1, name = "repo", fullName = "user/repo",
            description = "desc", ownerLogin = "user",
            htmlUrl = "html", language = "Java",
            stargazersCount = 50, forksCount = 10, watchersCount = 20,
            isPrivate = true, isFork = true,
            createdAt = "2020-01-01", updatedAt = "2024-01-01"
        )

        val result = entity.toDomain()

        assertEquals("repo", result.name)
        assertEquals("user", result.ownerLogin)
        assertTrue(result.isPrivate)
        assertTrue(result.isFork)
    }

    @Test
    fun `list toDomainList should map all items`() {
        val dtos = listOf(testDto, testDto.copy(id = 2, name = "repo2"))
        val result = dtos.toDomainList()

        assertEquals(2, result.size)
        assertEquals("test-repo", result[0].name)
        assertEquals("repo2", result[1].name)
    }

    @Test
    fun `nullable description should be preserved`() {
        val dto = testDto.copy(description = null)
        val result = dto.toDomain()
        assertNull(result.description)
    }
}
