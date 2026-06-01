package com.naniak.githubapi.core.di

import com.naniak.githubapi.feature.profile.domain.usecase.GetUserProfileUseCase
import com.naniak.githubapi.feature.repo_detail.domain.usecase.GetRepoDetailUseCase
import com.naniak.githubapi.feature.repo_detail.domain.usecase.GetUserReposUseCase
import com.naniak.githubapi.feature.search.domain.usecase.SearchUsersUseCase
import org.koin.dsl.module

val useCaseModule = module {
    factory { SearchUsersUseCase(get()) }
    factory { GetUserProfileUseCase(get()) }
    factory { GetUserReposUseCase(get()) }
    factory { GetRepoDetailUseCase(get()) }
}
