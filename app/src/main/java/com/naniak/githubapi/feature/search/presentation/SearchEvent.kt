package com.naniak.githubapi.feature.search.presentation

/**
 * One-shot events from the Search screen.
 */
sealed interface SearchEvent {
    data class OnQueryChange(val query: String) : SearchEvent
    data object OnSearch : SearchEvent
    data object OnClearQuery : SearchEvent
    data class OnUserClick(val username: String) : SearchEvent
}
