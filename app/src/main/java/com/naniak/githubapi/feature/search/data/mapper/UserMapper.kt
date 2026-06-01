package com.naniak.githubapi.feature.search.data.mapper

import com.naniak.githubapi.core.database.entity.UserEntity
import com.naniak.githubapi.feature.search.data.dto.UserDto
import com.naniak.githubapi.feature.search.domain.model.User

/**
 * Mapper functions following SRP — only responsible for data transformation.
 */
fun UserDto.toDomain(): User = User(
    id = id,
    login = login,
    avatarUrl = avatarUrl,
    htmlUrl = htmlUrl,
    type = type
)

fun UserDto.toEntity(): UserEntity = UserEntity(
    id = id,
    login = login,
    avatarUrl = avatarUrl,
    htmlUrl = htmlUrl,
    type = type
)

fun UserEntity.toDomain(): User = User(
    id = id,
    login = login,
    avatarUrl = avatarUrl,
    htmlUrl = htmlUrl,
    type = type
)

fun List<UserDto>.toDomainList(): List<User> = map { it.toDomain() }
fun List<UserDto>.toEntityList(): List<UserEntity> = map { it.toEntity() }
fun List<UserEntity>.toDomainListFromEntity(): List<User> = map { it.toDomain() }
