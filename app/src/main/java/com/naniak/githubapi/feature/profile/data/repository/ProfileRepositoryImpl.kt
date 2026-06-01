package com.naniak.githubapi.feature.profile.data.repository

import com.naniak.githubapi.core.database.dao.UserDao
import com.naniak.githubapi.core.network.GitHubApi
import com.naniak.githubapi.core.util.Result
import com.naniak.githubapi.feature.profile.data.mapper.toDomain
import com.naniak.githubapi.feature.profile.data.mapper.toEntity
import com.naniak.githubapi.feature.profile.data.mapper.toUserDetail
import com.naniak.githubapi.feature.profile.domain.model.UserDetail
import com.naniak.githubapi.feature.profile.domain.repository.ProfileRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

/**
 * Offline-first implementation:
 * 1. Emit cached data immediately if available
 * 2. Fetch fresh data from API
 * 3. Cache and emit fresh data
 * 4. If API fails and no cache, emit error
 */
class ProfileRepositoryImpl(
    private val api: GitHubApi,
    private val userDao: UserDao
) : ProfileRepository {

    override fun getUserProfile(username: String): Flow<Result<UserDetail>> = flow {
        emit(Result.Loading)

        // 1. Try cache first
        val cached = userDao.getUserByUsername(username)
        if (cached != null && cached.name != null) {
            emit(Result.Success(cached.toUserDetail()))
        }

        // 2. Fetch from API
        try {
            val dto = api.getUserDetail(username)
            // 3. Cache fresh data
            userDao.insertUser(dto.toEntity())
            // 4. Emit fresh data
            emit(Result.Success(dto.toDomain()))
        } catch (e: Exception) {
            if (cached == null) {
                emit(Result.Error(e, e.localizedMessage))
            }
            // If we already emitted cached data, silently fail
        }
    }
}
