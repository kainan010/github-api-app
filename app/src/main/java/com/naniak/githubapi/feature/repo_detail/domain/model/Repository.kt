package com.naniak.githubapi.feature.repo_detail.domain.model

data class Repository(
    val id: Long,
    val name: String,
    val fullName: String,
    val description: String?,
    val ownerLogin: String,
    val htmlUrl: String,
    val language: String?,
    val stargazersCount: Int,
    val forksCount: Int,
    val watchersCount: Int,
    val isPrivate: Boolean,
    val isFork: Boolean,
    val createdAt: String?,
    val updatedAt: String?
)
