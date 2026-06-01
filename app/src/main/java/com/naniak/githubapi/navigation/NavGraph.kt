package com.naniak.githubapi.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.naniak.githubapi.feature.profile.presentation.ProfileScreen
import com.naniak.githubapi.feature.repo_detail.presentation.RepoDetailScreen
import com.naniak.githubapi.feature.search.presentation.SearchScreen

object Routes {
    const val SEARCH = "search"
    const val PROFILE = "profile/{username}"
    const val REPO_DETAIL = "repo_detail/{owner}/{repo}"

    fun profile(username: String) = "profile/$username"
    fun repoDetail(owner: String, repo: String) = "repo_detail/$owner/$repo"
}

@Composable
fun NavGraph(
    navController: NavHostController
) {
    NavHost(
        navController = navController,
        startDestination = Routes.SEARCH
    ) {
        composable(Routes.SEARCH) {
            SearchScreen(
                onUserClick = { username ->
                    navController.navigate(Routes.profile(username))
                }
            )
        }

        composable(
            route = Routes.PROFILE,
            arguments = listOf(
                navArgument("username") { type = NavType.StringType }
            )
        ) {
            ProfileScreen(
                onBackClick = { navController.popBackStack() },
                onRepoClick = { owner, repo ->
                    navController.navigate(Routes.repoDetail(owner, repo))
                }
            )
        }

        composable(
            route = Routes.REPO_DETAIL,
            arguments = listOf(
                navArgument("owner") { type = NavType.StringType },
                navArgument("repo") { type = NavType.StringType }
            )
        ) {
            RepoDetailScreen(
                onBackClick = { navController.popBackStack() }
            )
        }
    }
}
