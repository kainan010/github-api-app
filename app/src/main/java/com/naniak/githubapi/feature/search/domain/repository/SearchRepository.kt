package com.naniak.githubapi.feature.search.domain.repository

import androidx.paging.PagingData
import com.naniak.githubapi.feature.search.domain.model.User
import kotlinx.coroutines.flow.Flow

/**
 * Search repository interface — Dependency Inversion Principle.
 * Domain layer defines the contract, data layer implements.
 */
interface SearchRepository {
    fun searchUsers(query: String): Flow<PagingData<User>>
    suspend fun getCachedUsers(query: String): List<User>
}
