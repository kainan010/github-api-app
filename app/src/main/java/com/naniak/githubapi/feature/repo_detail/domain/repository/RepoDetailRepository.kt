package com.naniak.githubapi.feature.repo_detail.domain.repository

import com.naniak.githubapi.core.util.Result
import com.naniak.githubapi.feature.repo_detail.domain.model.Repository
import kotlinx.coroutines.flow.Flow

interface RepoDetailRepository {
    fun getUserRepos(username: String): Flow<Result<List<Repository>>>
    fun getRepoDetail(owner: String, repo: String): Flow<Result<Repository>>
}
