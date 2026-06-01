package com.naniak.githubapi.feature.repo_detail.presentation

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.naniak.githubapi.core.util.Result
import com.naniak.githubapi.feature.repo_detail.domain.usecase.GetRepoDetailUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class RepoDetailViewModel(
    savedStateHandle: SavedStateHandle,
    private val getRepoDetailUseCase: GetRepoDetailUseCase
) : ViewModel() {

    private val owner: String = checkNotNull(savedStateHandle["owner"])
    private val repo: String = checkNotNull(savedStateHandle["repo"])

    private val _uiState = MutableStateFlow<RepoDetailUiState>(RepoDetailUiState.Loading)
    val uiState: StateFlow<RepoDetailUiState> = _uiState.asStateFlow()

    init {
        loadRepoDetail()
    }

    fun loadRepoDetail() {
        viewModelScope.launch {
            getRepoDetailUseCase(owner, repo).collect { result ->
                _uiState.value = when (result) {
                    is Result.Loading -> RepoDetailUiState.Loading
                    is Result.Success -> RepoDetailUiState.Success(result.data)
                    is Result.Error -> RepoDetailUiState.Error(
                        result.message ?: "Failed to load repository"
                    )
                }
            }
        }
    }
}
