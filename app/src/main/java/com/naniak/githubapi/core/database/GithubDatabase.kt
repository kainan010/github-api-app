package com.naniak.githubapi.core.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.naniak.githubapi.core.database.dao.RepositoryDao
import com.naniak.githubapi.core.database.dao.UserDao
import com.naniak.githubapi.core.database.entity.RepositoryEntity
import com.naniak.githubapi.core.database.entity.UserEntity

@Database(
    entities = [
        UserEntity::class,
        RepositoryEntity::class
    ],
    version = 1,
    exportSchema = true
)
abstract class GithubDatabase : RoomDatabase() {
    abstract fun userDao(): UserDao
    abstract fun repositoryDao(): RepositoryDao
}
