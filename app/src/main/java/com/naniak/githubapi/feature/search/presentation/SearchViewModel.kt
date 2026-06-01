package com.naniak.githubapi.feature.search.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.PagingData
import androidx.paging.cachedIn
import com.naniak.githubapi.feature.search.domain.model.User
import com.naniak.githubapi.feature.search.domain.usecase.SearchUsersUseCase
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.flatMapLatest

/**
 * ViewModel for the Search screen.
 * Single Responsibility: manages UI state and delegates business logic to use cases.
 */
@OptIn(FlowPreview::class, ExperimentalCoroutinesApi::class)
class SearchViewModel(
    private val searchUsersUseCase: SearchUsersUseCase
) : ViewModel() {

    private val _query = MutableStateFlow("")
    val query: StateFlow<String> = _query.asStateFlow()

    private val _uiState = MutableStateFlow<SearchUiState>(SearchUiState.Idle)
    val uiState: StateFlow<SearchUiState> = _uiState.asStateFlow()

    val pagingData: Flow<PagingData<User>> = _query
        .debounce(500L)
        .filter { it.isNotBlank() }
        .distinctUntilChanged()
        .flatMapLatest { query ->
            _uiState.value = SearchUiState.Success(query)
            searchUsersUseCase(query)
        }
        .cachedIn(viewModelScope)

    fun onEvent(event: SearchEvent) {
        when (event) {
            is SearchEvent.OnQueryChange -> {
                _query.value = event.query
                if (event.query.isBlank()) {
                    _uiState.value = SearchUiState.Idle
                }
            }
            is SearchEvent.OnSearch -> {
                if (_query.value.isNotBlank()) {
                    _uiState.value = SearchUiState.Loading
                    // Trigger reflow by updating query
                    val current = _query.value
                    _query.value = ""
                    _query.value = current
                }
            }
            is SearchEvent.OnClearQuery -> {
                _query.value = ""
                _uiState.value = SearchUiState.Idle
            }
            is SearchEvent.OnUserClick -> {
                // Navigation handled at screen level
            }
        }
    }
}
