package com.naniak.githubapi.feature.profile.presentation

import com.naniak.githubapi.feature.profile.domain.model.UserDetail
import com.naniak.githubapi.feature.repo_detail.domain.model.Repository

sealed interface ProfileUiState {
    data object Loading : ProfileUiState
    data class Success(
        val user: UserDetail,
        val repos: List<Repository> = emptyList(),
        val isLoadingRepos: Boolean = true
    ) : ProfileUiState
    data class Error(val message: String) : ProfileUiState
}
