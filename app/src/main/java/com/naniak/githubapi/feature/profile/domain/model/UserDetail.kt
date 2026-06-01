package com.naniak.githubapi.feature.profile.domain.model

data class UserDetail(
    val id: Long,
    val login: String,
    val avatarUrl: String,
    val htmlUrl: String,
    val name: String?,
    val bio: String?,
    val location: String?,
    val company: String?,
    val blog: String?,
    val publicRepos: Int,
    val followers: Int,
    val following: Int,
    val createdAt: String?
)
