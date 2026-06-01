package com.naniak.githubapi.core.database.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.naniak.githubapi.core.database.entity.RepositoryEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface RepositoryDao {

    @Query("SELECT * FROM repositories WHERE ownerLogin = :ownerLogin ORDER BY stargazersCount DESC")
    fun getRepositoriesByOwner(ownerLogin: String): Flow<List<RepositoryEntity>>

    @Query("SELECT * FROM repositories WHERE id = :id LIMIT 1")
    suspend fun getRepositoryById(id: Long): RepositoryEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertRepositories(repositories: List<RepositoryEntity>)

    @Query("DELETE FROM repositories WHERE ownerLogin = :ownerLogin")
    suspend fun deleteByOwner(ownerLogin: String)

    @Query("DELETE FROM repositories")
    suspend fun clearAll()
}
