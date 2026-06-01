package com.naniak.githubapi.core.network

import com.naniak.githubapi.feature.profile.data.dto.UserDetailDto
import com.naniak.githubapi.feature.repo_detail.data.dto.RepositoryDto
import com.naniak.githubapi.feature.search.data.dto.SearchResponseDto
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

/**
 * GitHub REST API v3 interface.
 * Follows Interface Segregation Principle — only declares endpoints actually used.
 */
interface GitHubApi {

    @GET("search/users")
    suspend fun searchUsers(
        @Query("q") query: String,
        @Query("page") page: Int = 1,
        @Query("per_page") perPage: Int = NetworkConstants.DEFAULT_PAGE_SIZE
    ): SearchResponseDto

    @GET("users/{username}")
    suspend fun getUserDetail(
        @Path("username") username: String
    ): UserDetailDto

    @GET("users/{username}/repos")
    suspend fun getUserRepos(
        @Path("username") username: String,
        @Query("page") page: Int = 1,
        @Query("per_page") perPage: Int = NetworkConstants.DEFAULT_PAGE_SIZE,
        @Query("sort") sort: String = "updated"
    ): List<RepositoryDto>
}
