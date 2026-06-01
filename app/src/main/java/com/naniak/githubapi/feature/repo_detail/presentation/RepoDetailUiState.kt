package com.naniak.githubapi.feature.repo_detail.presentation

import com.naniak.githubapi.feature.repo_detail.domain.model.Repository

sealed interface RepoDetailUiState {
    data object Loading : RepoDetailUiState
    data class Success(val repo: Repository) : RepoDetailUiState
    data class Error(val message: String) : RepoDetailUiState
}
