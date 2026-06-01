package com.naniak.githubapi.feature.search.data.mapper

import com.naniak.githubapi.core.database.entity.UserEntity
import com.naniak.githubapi.feature.search.data.dto.UserDto
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

class UserMapperTest {

    @Test
    fun `UserDto toDomain should map all fields correctly`() {
        val dto = UserDto(
            id = 1,
            login = "testuser",
            avatarUrl = "https://avatar.url",
            htmlUrl = "https://github.com/testuser",
            type = "User",
            score = 100.0
        )

        val result = dto.toDomain()

        assertEquals(1, result.id)
        assertEquals("testuser", result.login)
        assertEquals("https://avatar.url", result.avatarUrl)
        assertEquals("https://github.com/testuser", result.htmlUrl)
        assertEquals("User", result.type)
    }

    @Test
    fun `UserDto toEntity should map all fields correctly`() {
        val dto = UserDto(
            id = 1,
            login = "testuser",
            avatarUrl = "https://avatar.url",
            htmlUrl = "https://github.com/testuser",
            type = "User"
        )

        val result = dto.toEntity()

        assertEquals(1, result.id)
        assertEquals("testuser", result.login)
        assertEquals("https://avatar.url", result.avatarUrl)
        assertEquals("https://github.com/testuser", result.htmlUrl)
        assertEquals("User", result.type)
    }

    @Test
    fun `UserEntity toDomain should map all fields correctly`() {
        val entity = UserEntity(
            id = 1,
            login = "testuser",
            avatarUrl = "https://avatar.url",
            htmlUrl = "https://github.com/testuser",
            type = "User"
        )

        val result = entity.toDomain()

        assertEquals(1, result.id)
        assertEquals("testuser", result.login)
        assertEquals("https://avatar.url", result.avatarUrl)
        assertEquals("https://github.com/testuser", result.htmlUrl)
        assertEquals("User", result.type)
    }

    @Test
    fun `list toDomainList should map all items`() {
        val dtos = listOf(
            UserDto(1, "user1", "avatar1", "html1", "User"),
            UserDto(2, "user2", "avatar2", "html2", "Organization")
        )

        val result = dtos.toDomainList()

        assertEquals(2, result.size)
        assertEquals("user1", result[0].login)
        assertEquals("user2", result[1].login)
    }

    @Test
    fun `empty list should return empty domain list`() {
        val dtos = emptyList<UserDto>()
        val result = dtos.toDomainList()
        assertTrue(result.isEmpty())
    }
}
