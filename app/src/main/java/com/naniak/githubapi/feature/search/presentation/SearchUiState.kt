package com.naniak.githubapi.feature.search.presentation

/**
 * Sealed interface for Search screen UI states.
 * Follows ISP — each state only contains relevant data.
 */
sealed interface SearchUiState {
    data object Idle : SearchUiState
    data object Loading : SearchUiState
    data class Success(val query: String) : SearchUiState
    data class Error(val message: String) : SearchUiState
    data object Empty : SearchUiState
}
