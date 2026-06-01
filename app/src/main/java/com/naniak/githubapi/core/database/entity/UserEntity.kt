package com.naniak.githubapi.core.database.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "users")
data class UserEntity(
    @PrimaryKey
    val id: Long,
    val login: String,
    val avatarUrl: String,
    val htmlUrl: String,
    val type: String,
    // Detail fields (nullable — populated when user detail is fetched)
    val name: String? = null,
    val bio: String? = null,
    val location: String? = null,
    val company: String? = null,
    val blog: String? = null,
    val publicRepos: Int? = null,
    val followers: Int? = null,
    val following: Int? = null,
    val createdAt: String? = null,
    val lastUpdated: Long = System.currentTimeMillis()
)
