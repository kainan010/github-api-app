package com.naniak.githubapi.core.di

import com.naniak.githubapi.feature.profile.data.repository.ProfileRepositoryImpl
import com.naniak.githubapi.feature.profile.domain.repository.ProfileRepository
import com.naniak.githubapi.feature.repo_detail.data.repository.RepoDetailRepositoryImpl
import com.naniak.githubapi.feature.repo_detail.domain.repository.RepoDetailRepository
import com.naniak.githubapi.feature.search.data.repository.SearchRepositoryImpl
import com.naniak.githubapi.feature.search.domain.repository.SearchRepository
import org.koin.dsl.module

val repositoryModule = module {
    single<SearchRepository> { SearchRepositoryImpl(get(), get()) }
    single<ProfileRepository> { ProfileRepositoryImpl(get(), get()) }
    single<RepoDetailRepository> { RepoDetailRepositoryImpl(get(), get()) }
}
