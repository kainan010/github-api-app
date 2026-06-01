package com.naniak.githubapi.feature.repo_detail.data.repository

import com.naniak.githubapi.core.database.dao.RepositoryDao
import com.naniak.githubapi.core.network.GitHubApi
import com.naniak.githubapi.core.util.Result
import com.naniak.githubapi.feature.repo_detail.data.mapper.toDomain
import com.naniak.githubapi.feature.repo_detail.data.mapper.toDomainList
import com.naniak.githubapi.feature.repo_detail.data.mapper.toDomainListFromEntity
import com.naniak.githubapi.feature.repo_detail.data.mapper.toEntityList
import com.naniak.githubapi.feature.repo_detail.domain.model.Repository
import com.naniak.githubapi.feature.repo_detail.domain.repository.RepoDetailRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flow

class RepoDetailRepositoryImpl(
    private val api: GitHubApi,
    private val repositoryDao: RepositoryDao
) : RepoDetailRepository {

    override fun getUserRepos(username: String): Flow<Result<List<Repository>>> = flow {
        emit(Result.Loading)

        val cached = repositoryDao.getRepositoriesByOwner(username).first()
        if (cached.isNotEmpty()) {
            emit(Result.Success(cached.toDomainListFromEntity()))
        }

        try {
            val dtos = api.getUserRepos(username)
            repositoryDao.deleteByOwner(username)
            repositoryDao.insertRepositories(dtos.toEntityList())
            emit(Result.Success(dtos.toDomainList()))
        } catch (e: Exception) {
            if (cached.isEmpty()) {
                emit(Result.Error(e, e.localizedMessage))
            }
        }
    }

    override fun getRepoDetail(owner: String, repo: String): Flow<Result<Repository>> = flow {
        emit(Result.Loading)

        val allRepos = repositoryDao.getRepositoriesByOwner(owner).first()
        val cachedRepo = allRepos.find { it.name == repo }

        if (cachedRepo != null) {
            emit(Result.Success(cachedRepo.toDomain()))
        }

        try {
            val dtos = api.getUserRepos(owner)
            repositoryDao.deleteByOwner(owner)
            repositoryDao.insertRepositories(dtos.toEntityList())
            val found = dtos.find { it.name == repo }
            if (found != null) {
                emit(Result.Success(found.toDomain()))
            } else if (cachedRepo == null) {
                emit(Result.Error(Exception("Repository not found"), "Repository not found"))
            }
        } catch (e: Exception) {
            if (cachedRepo == null) {
                emit(Result.Error(e, e.localizedMessage))
            }
        }
    }
}
