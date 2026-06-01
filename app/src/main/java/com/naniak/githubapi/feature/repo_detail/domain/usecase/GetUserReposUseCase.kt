package com.naniak.githubapi.feature.repo_detail.domain.usecase

import com.naniak.githubapi.core.util.Result
import com.naniak.githubapi.feature.repo_detail.domain.model.Repository
import com.naniak.githubapi.feature.repo_detail.domain.repository.RepoDetailRepository
import kotlinx.coroutines.flow.Flow

class GetUserReposUseCase(
    private val repository: RepoDetailRepository
) {
    operator fun invoke(username: String): Flow<Result<List<Repository>>> {
        require(username.isNotBlank()) { "Username must not be blank" }
        return repository.getUserRepos(username)
    }
}
