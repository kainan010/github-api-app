package com.naniak.githubapi.core.database.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "repositories")
data class RepositoryEntity(
    @PrimaryKey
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
    val updatedAt: String?,
    val lastUpdated: Long = System.currentTimeMillis()
)
