package com.naniak.githubapi.feature.profile.data.mapper

import com.naniak.githubapi.core.database.entity.UserEntity
import com.naniak.githubapi.feature.profile.data.dto.UserDetailDto
import com.naniak.githubapi.feature.profile.domain.model.UserDetail

fun UserDetailDto.toDomain(): UserDetail = UserDetail(
    id = id,
    login = login,
    avatarUrl = avatarUrl,
    htmlUrl = htmlUrl,
    name = name,
    bio = bio,
    location = location,
    company = company,
    blog = blog,
    publicRepos = publicRepos,
    followers = followers,
    following = following,
    createdAt = createdAt
)

fun UserDetailDto.toEntity(): UserEntity = UserEntity(
    id = id,
    login = login,
    avatarUrl = avatarUrl,
    htmlUrl = htmlUrl,
    type = type,
    name = name,
    bio = bio,
    location = location,
    company = company,
    blog = blog,
    publicRepos = publicRepos,
    followers = followers,
    following = following,
    createdAt = createdAt
)

fun UserEntity.toUserDetail(): UserDetail = UserDetail(
    id = id,
    login = login,
    avatarUrl = avatarUrl,
    htmlUrl = htmlUrl,
    name = name,
    bio = bio,
    location = location,
    company = company,
    blog = blog,
    publicRepos = publicRepos ?: 0,
    followers = followers ?: 0,
    following = following ?: 0,
    createdAt = createdAt
)
