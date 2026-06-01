package com.naniak.githubapi.feature.search.data.paging

import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.naniak.githubapi.core.database.dao.UserDao
import com.naniak.githubapi.core.network.GitHubApi
import com.naniak.githubapi.feature.search.data.mapper.toDomain
import com.naniak.githubapi.feature.search.data.mapper.toEntityList
import com.naniak.githubapi.feature.search.domain.model.User

/**
 * PagingSource that fetches from API and caches to Room.
 * Single Responsibility: only handles pagination logic.
 */
class SearchPagingSource(
    private val api: GitHubApi,
    private val userDao: UserDao,
    private val query: String
) : PagingSource<Int, User>() {

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, User> {
        val page = params.key ?: 1
        return try {
            val response = api.searchUsers(
                query = query,
                page = page,
                perPage = params.loadSize
            )
            
            // Cache results to Room
            userDao.insertUsers(response.items.toEntityList())

            val users = response.items.map { it.toDomain() }
            LoadResult.Page(
                data = users,
                prevKey = if (page == 1) null else page - 1,
                nextKey = if (users.isEmpty()) null else page + 1
            )
        } catch (e: Exception) {
            LoadResult.Error(e)
        }
    }

    override fun getRefreshKey(state: PagingState<Int, User>): Int? {
        return state.anchorPosition?.let { anchorPosition ->
            state.closestPageToPosition(anchorPosition)?.prevKey?.plus(1)
                ?: state.closestPageToPosition(anchorPosition)?.nextKey?.minus(1)
        }
    }
}
