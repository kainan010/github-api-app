package com.naniak.githubapi.feature.profile.domain.usecase

import com.naniak.githubapi.core.util.Result
import com.naniak.githubapi.feature.profile.domain.model.UserDetail
import com.naniak.githubapi.feature.profile.domain.repository.ProfileRepository
import kotlinx.coroutines.flow.Flow

class GetUserProfileUseCase(
    private val repository: ProfileRepository
) {
    operator fun invoke(username: String): Flow<Result<UserDetail>> {
        require(username.isNotBlank()) { "Username must not be blank" }
        return repository.getUserProfile(username)
    }
}
