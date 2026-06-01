package com.naniak.githubapi.core.di

import com.naniak.githubapi.feature.profile.presentation.ProfileViewModel
import com.naniak.githubapi.feature.repo_detail.presentation.RepoDetailViewModel
import com.naniak.githubapi.feature.search.presentation.SearchViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val viewModelModule = module {
    viewModelOf(::SearchViewModel)
    viewModelOf(::ProfileViewModel)
    viewModelOf(::RepoDetailViewModel)
}
