package com.naniak.githubapi.feature.profile.domain.repository

import com.naniak.githubapi.core.util.Result
import com.naniak.githubapi.feature.profile.domain.model.UserDetail
import kotlinx.coroutines.flow.Flow

interface ProfileRepository {
    fun getUserProfile(username: String): Flow<Result<UserDetail>>
}
