package com.naniak.githubapi.feature.repo_detail.domain.usecase

import com.naniak.githubapi.core.util.Result
import com.naniak.githubapi.feature.repo_detail.domain.model.Repository
import com.naniak.githubapi.feature.repo_detail.domain.repository.RepoDetailRepository
import kotlinx.coroutines.flow.Flow

class GetRepoDetailUseCase(
    private val repository: RepoDetailRepository
) {
    operator fun invoke(owner: String, repoName: String): Flow<Result<Repository>> {
        require(owner.isNotBlank()) { "Owner must not be blank" }
        require(repoName.isNotBlank()) { "Repository name must not be blank" }
        return repository.getRepoDetail(owner, repoName)
    }
}
