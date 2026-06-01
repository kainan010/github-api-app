package com.naniak.githubapi.feature.profile.presentation

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.AccountTree
import androidx.compose.material.icons.filled.Business
import androidx.compose.material.icons.filled.FolderOpen
import androidx.compose.material.icons.filled.Link
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.PersonOutline
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.naniak.githubapi.core.ui.components.ErrorMessage
import com.naniak.githubapi.core.ui.components.FullScreenLoading
import com.naniak.githubapi.core.ui.components.LoadingIndicator
import com.naniak.githubapi.core.ui.theme.AppColors
import com.naniak.githubapi.feature.profile.domain.model.UserDetail
import com.naniak.githubapi.feature.repo_detail.domain.model.Repository
import org.koin.androidx.compose.koinViewModel
import androidx.compose.ui.tooling.preview.Preview


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen(
    onBackClick: () -> Unit,
    onRepoClick: (owner: String, repo: String) -> Unit,
    viewModel: ProfileViewModel? = null
) {
    if ((LocalInspectionMode.current || LocalView.current.isInEditMode) && viewModel == null) {
        FullScreenLoading() // Just a placeholder for preview
        return
    }
    val actualViewModel = viewModel ?: koinViewModel<ProfileViewModel>()
    val uiState by actualViewModel.uiState.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        // Top Bar
        TopAppBar(
            title = {
                Text(
                    text = when (val state = uiState) {
                        is ProfileUiState.Success -> state.user.login
                        else -> "Profile"
                    },
                    color = AppColors.TextPrimary
                )
            },
            navigationIcon = {
                IconButton(onClick = onBackClick) {
                    Icon(
                        Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Back",
                        tint = AppColors.ElectricCyan
                    )
                }
            },
            colors = TopAppBarDefaults.topAppBarColors(
                containerColor = AppColors.ElevatedSurface
            )
        )

        when (val state = uiState) {
            is ProfileUiState.Loading -> FullScreenLoading()
            is ProfileUiState.Error -> ErrorMessage(
                message = state.message,
                onRetry = { actualViewModel.loadProfile() }
            )
            is ProfileUiState.Success -> ProfileContent(
                user = state.user,
                repos = state.repos,
                isLoadingRepos = state.isLoadingRepos,
                onRepoClick = onRepoClick
            )
        }
    }
}

@Composable
private fun ProfileContent(
    user: UserDetail,
    repos: List<Repository>,
    isLoadingRepos: Boolean,
    onRepoClick: (owner: String, repo: String) -> Unit
) {
    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Profile Header
        item {
            ProfileHeader(user = user)
        }

        // Stats
        item {
            StatsRow(user = user)
        }

        // Bio & Info
        item {
            UserInfoSection(user = user)
        }

        // Repos Header
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Repositories",
                    style = MaterialTheme.typography.titleLarge,
                    color = AppColors.ElectricCyan,
                    fontWeight = FontWeight.Bold
                )
                if (isLoadingRepos) {
                    LoadingIndicator(dotSize = 8.dp)
                }
            }
        }

        // Repos List
        items(repos, key = { it.id }) { repo ->
            RepoCard(
                repo = repo,
                onClick = { onRepoClick(user.login, repo.name) }
            )
        }
    }
}

@Composable
private fun ProfileHeader(user: UserDetail) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Avatar with glow
        Box(
            modifier = Modifier
                .size(120.dp)
                .border(
                    width = 3.dp,
                    brush = Brush.linearGradient(AppColors.GradientPurpleCyan),
                    shape = CircleShape
                )
                .padding(4.dp)
        ) {
            AsyncImage(
                model = user.avatarUrl,
                contentDescription = "${user.login} avatar",
                modifier = Modifier
                    .fillMaxSize()
                    .clip(CircleShape),
                contentScale = ContentScale.Crop
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = user.name ?: user.login,
            style = MaterialTheme.typography.headlineMedium,
            color = AppColors.TextPrimary,
            fontWeight = FontWeight.Bold
        )

        if (user.name != null) {
            Text(
                text = "@${user.login}",
                style = MaterialTheme.typography.bodyLarge,
                color = AppColors.NeonPurple
            )
        }
    }
}

@Composable
private fun StatsRow(user: UserDetail) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceEvenly
    ) {
        StatItem(
            icon = Icons.Default.FolderOpen,
            value = user.publicRepos.toString(),
            label = "Repos",
            color = AppColors.ElectricCyan
        )
        StatItem(
            icon = Icons.Default.Person,
            value = user.followers.toString(),
            label = "Followers",
            color = AppColors.NeonPurple
        )
        StatItem(
            icon = Icons.Default.PersonOutline,
            value = user.following.toString(),
            label = "Following",
            color = AppColors.MatrixGreen
        )
    }
}

@Composable
private fun StatItem(
    icon: ImageVector,
    value: String,
    label: String,
    color: androidx.compose.ui.graphics.Color
) {
    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = AppColors.DarkSurface
        ),
        border = BorderStroke(0.5.dp, color.copy(alpha = 0.3f))
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 24.dp, vertical = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = color,
                modifier = Modifier.size(24.dp)
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = value,
                style = MaterialTheme.typography.titleLarge,
                color = AppColors.TextPrimary,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = label,
                style = MaterialTheme.typography.bodySmall,
                color = AppColors.TextSecondary
            )
        }
    }
}

@Composable
private fun UserInfoSection(user: UserDetail) {
    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = AppColors.DarkSurface
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            user.bio?.let { bio ->
                Text(
                    text = bio,
                    style = MaterialTheme.typography.bodyLarge,
                    color = AppColors.TextPrimary
                )
                HorizontalDivider(color = AppColors.CardSurface)
            }
            user.company?.let {
                InfoRow(icon = Icons.Default.Business, text = it)
            }
            user.location?.let {
                InfoRow(icon = Icons.Default.LocationOn, text = it)
            }
            user.blog?.takeIf { it.isNotBlank() }?.let {
                InfoRow(icon = Icons.Default.Link, text = it)
            }
        }
    }
}

@Composable
private fun InfoRow(icon: ImageVector, text: String) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = AppColors.TextSecondary,
            modifier = Modifier.size(18.dp)
        )
        Spacer(modifier = Modifier.width(8.dp))
        Text(
            text = text,
            style = MaterialTheme.typography.bodyMedium,
            color = AppColors.TextSecondary
        )
    }
}

@Composable
private fun RepoCard(
    repo: Repository,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = AppColors.DarkSurface
        ),
        border = BorderStroke(0.5.dp, AppColors.CardSurface)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = repo.name,
                    style = MaterialTheme.typography.titleMedium,
                    color = AppColors.ElectricCyan,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.weight(1f),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                if (repo.isFork) {
                    Surface(
                        shape = RoundedCornerShape(6.dp),
                        color = AppColors.NeonPurple.copy(alpha = 0.2f)
                    ) {
                        Text(
                            text = "Fork",
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp),
                            style = MaterialTheme.typography.labelSmall,
                            color = AppColors.NeonPurple
                        )
                    }
                }
            }

            repo.description?.let { desc ->
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = desc,
                    style = MaterialTheme.typography.bodyMedium,
                    color = AppColors.TextSecondary,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                repo.language?.let { lang ->
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(10.dp)
                                .background(AppColors.MatrixGreen, CircleShape)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = lang,
                            style = MaterialTheme.typography.bodySmall,
                            color = AppColors.TextSecondary
                        )
                    }
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        Icons.Default.Star,
                        contentDescription = null,
                        tint = AppColors.NeonYellow,
                        modifier = Modifier.size(14.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = repo.stargazersCount.toString(),
                        style = MaterialTheme.typography.bodySmall,
                        color = AppColors.TextSecondary
                    )
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        Icons.Default.AccountTree,
                        contentDescription = null,
                        tint = AppColors.ElectricCyan,
                        modifier = Modifier.size(14.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = repo.forksCount.toString(),
                        style = MaterialTheme.typography.bodySmall,
                        color = AppColors.TextSecondary
                    )
                }
            }
        }
    }
}

@Preview(name = "Repo Card - Cyberpunk", showBackground = true, backgroundColor = 0xFF0A0E1A)
@Composable
fun RepoCardPreview() {
    val mockRepo = Repository(
        id = 1,
        name = "github-api-app",
        fullName = "kainan010/github-api-app",
        description = "Android Native Modern Client in Jetpack Compose + Koin + Room",
        ownerLogin = "kainan010",
        htmlUrl = "https://github.com/kainan010/github-api-app",
        stargazersCount = 99,
        watchersCount = 10,
        forksCount = 5,
        language = "Kotlin",
        createdAt = "2026-05-01T00:00:00Z",
        updatedAt = "2026-06-01T00:00:00Z",
        isPrivate = false,
        isFork = false
    )
    MaterialTheme {
        Box(
            modifier = Modifier
                .background(androidx.compose.ui.graphics.Color(0xFF0A0E1A))
                .padding(16.dp)
        ) {
            RepoCard(repo = mockRepo, onClick = {})
        }
    }
}

@Preview(name = "Profile Screen - Cyberpunk", showBackground = true, backgroundColor = 0xFF0A0E1A)
@Composable
fun ProfileContentPreview() {
    val mockUser = UserDetail(
        login = "kainan010",
        id = 1,
        avatarUrl = "",
        htmlUrl = "https://github.com/kainan010",
        name = "Kainan",
        company = "Company Inc.",
        blog = "https://kainan.dev",
        location = "São Paulo, Brazil",
        bio = "Android Developer | Modern Cyberpunk UI/UX Enthusiast",
        publicRepos = 42,
        followers = 1337,
        following = 150,
        createdAt = "2020-01-01T00:00:00Z"
    )
    val mockRepo = Repository(
        id = 1,
        name = "github-api-app",
        fullName = "kainan010/github-api-app",
        description = "Android Native Modern Client in Jetpack Compose + Koin + Room",
        ownerLogin = "kainan010",
        htmlUrl = "https://github.com/kainan010/github-api-app",
        stargazersCount = 99,
        watchersCount = 10,
        forksCount = 5,
        language = "Kotlin",
        createdAt = "2026-05-01T00:00:00Z",
        updatedAt = "2026-06-01T00:00:00Z",
        isPrivate = false,
        isFork = false
    )
    MaterialTheme {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(androidx.compose.ui.graphics.Color(0xFF0A0E1A))
        ) {
            ProfileContent(
                user = mockUser,
                repos = listOf(mockRepo, mockRepo.copy(id = 2, name = "koin-compose")),
                isLoadingRepos = false,
                onRepoClick = { _, _ -> }
            )
        }
    }
}
