package com.naniak.githubapi.core.di

import androidx.room.Room
import com.naniak.githubapi.core.database.GithubDatabase
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

val databaseModule = module {

    single {
        Room.databaseBuilder(
            androidContext(),
            GithubDatabase::class.java,
            "github_database"
        )
            .fallbackToDestructiveMigration()
            .build()
    }

    single { get<GithubDatabase>().userDao() }

    single { get<GithubDatabase>().repositoryDao() }
}
