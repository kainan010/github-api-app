package com.naniak.githubapi.feature.profile.presentation

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.naniak.githubapi.core.util.Result
import com.naniak.githubapi.feature.profile.domain.usecase.GetUserProfileUseCase
import com.naniak.githubapi.feature.repo_detail.domain.usecase.GetUserReposUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class ProfileViewModel(
    savedStateHandle: SavedStateHandle,
    private val getUserProfileUseCase: GetUserProfileUseCase,
    private val getUserReposUseCase: GetUserReposUseCase
) : ViewModel() {

    private val username: String = checkNotNull(savedStateHandle["username"])

    private val _uiState = MutableStateFlow<ProfileUiState>(ProfileUiState.Loading)
    val uiState: StateFlow<ProfileUiState> = _uiState.asStateFlow()

    init {
        loadProfile()
    }

    fun loadProfile() {
        viewModelScope.launch {
            getUserProfileUseCase(username).collect { result ->
                when (result) {
                    is Result.Loading -> _uiState.value = ProfileUiState.Loading
                    is Result.Success -> {
                        _uiState.value = ProfileUiState.Success(
                            user = result.data,
                            isLoadingRepos = true
                        )
                        loadRepos()
                    }
                    is Result.Error -> _uiState.value = ProfileUiState.Error(
                        message = result.message ?: "Failed to load profile"
                    )
                }
            }
        }
    }

    private fun loadRepos() {
        viewModelScope.launch {
            getUserReposUseCase(username).collect { result ->
                val currentState = _uiState.value
                if (currentState is ProfileUiState.Success) {
                    when (result) {
                        is Result.Success -> {
                            _uiState.value = currentState.copy(
                                repos = result.data,
                                isLoadingRepos = false
                            )
                        }
                        is Result.Error -> {
                            _uiState.value = currentState.copy(isLoadingRepos = false)
                        }
                        is Result.Loading -> { /* keep current state */ }
                    }
                }
            }
        }
    }
}
