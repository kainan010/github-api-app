package com.naniak.githubapi.feature.search.data.repository

import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import com.naniak.githubapi.core.database.dao.UserDao
import com.naniak.githubapi.core.network.GitHubApi
import com.naniak.githubapi.core.network.NetworkConstants
import com.naniak.githubapi.feature.search.data.mapper.toDomainListFromEntity
import com.naniak.githubapi.feature.search.data.paging.SearchPagingSource
import com.naniak.githubapi.feature.search.domain.model.User
import com.naniak.githubapi.feature.search.domain.repository.SearchRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first

/**
 * Implementation of SearchRepository — follows OCP (open for extension via new data sources).
 */
class SearchRepositoryImpl(
    private val api: GitHubApi,
    private val userDao: UserDao
) : SearchRepository {

    override fun searchUsers(query: String): Flow<PagingData<User>> {
        return Pager(
            config = PagingConfig(
                pageSize = NetworkConstants.DEFAULT_PAGE_SIZE,
                enablePlaceholders = false,
                prefetchDistance = 5
            ),
            pagingSourceFactory = { SearchPagingSource(api, userDao, query) }
        ).flow
    }

    override suspend fun getCachedUsers(query: String): List<User> {
        return userDao.searchUsers(query).first().toDomainListFromEntity()
    }
}
