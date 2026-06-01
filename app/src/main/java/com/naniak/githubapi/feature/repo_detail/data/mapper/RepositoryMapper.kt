package com.naniak.githubapi.feature.repo_detail.data.mapper

import com.naniak.githubapi.core.database.entity.RepositoryEntity
import com.naniak.githubapi.feature.repo_detail.data.dto.RepositoryDto
import com.naniak.githubapi.feature.repo_detail.domain.model.Repository

fun RepositoryDto.toDomain(): Repository = Repository(
    id = id,
    name = name,
    fullName = fullName,
    description = description,
    ownerLogin = owner.login,
    htmlUrl = htmlUrl,
    language = language,
    stargazersCount = stargazersCount,
    forksCount = forksCount,
    watchersCount = watchersCount,
    isPrivate = isPrivate,
    isFork = isFork,
    createdAt = createdAt,
    updatedAt = updatedAt
)

fun RepositoryDto.toEntity(): RepositoryEntity = RepositoryEntity(
    id = id,
    name = name,
    fullName = fullName,
    description = description,
    ownerLogin = owner.login,
    htmlUrl = htmlUrl,
    language = language,
    stargazersCount = stargazersCount,
    forksCount = forksCount,
    watchersCount = watchersCount,
    isPrivate = isPrivate,
    isFork = isFork,
    createdAt = createdAt,
    updatedAt = updatedAt
)

fun RepositoryEntity.toDomain(): Repository = Repository(
    id = id,
    name = name,
    fullName = fullName,
    description = description,
    ownerLogin = ownerLogin,
    htmlUrl = htmlUrl,
    language = language,
    stargazersCount = stargazersCount,
    forksCount = forksCount,
    watchersCount = watchersCount,
    isPrivate = isPrivate,
    isFork = isFork,
    createdAt = createdAt,
    updatedAt = updatedAt
)

fun List<RepositoryDto>.toDomainList(): List<Repository> = map { it.toDomain() }
fun List<RepositoryDto>.toEntityList(): List<RepositoryEntity> = map { it.toEntity() }
fun List<RepositoryEntity>.toDomainListFromEntity(): List<Repository> = map { it.toDomain() }
