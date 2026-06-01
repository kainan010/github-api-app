package com.naniak.githubapi.feature.search.domain.model

/**
 * Domain model for a GitHub user (search result).
 * Clean model with no framework dependencies — follows DIP.
 */
data class User(
    val id: Long,
    val login: String,
    val avatarUrl: String,
    val htmlUrl: String,
    val type: String
)
