package com.naniak.githubapi.feature.search.domain.usecase

import androidx.paging.PagingData
import com.naniak.githubapi.feature.search.domain.model.User
import com.naniak.githubapi.feature.search.domain.repository.SearchRepository
import kotlinx.coroutines.flow.Flow

/**
 * Use case for searching GitHub users.
 * Single Responsibility: encapsulates the search business logic.
 * Currently a thin wrapper, but allows adding validation, analytics, etc.
 */
class SearchUsersUseCase(
    private val repository: SearchRepository
) {
    operator fun invoke(query: String): Flow<PagingData<User>> {
        require(query.isNotBlank()) { "Search query must not be blank" }
        return repository.searchUsers(query.trim())
    }
}
