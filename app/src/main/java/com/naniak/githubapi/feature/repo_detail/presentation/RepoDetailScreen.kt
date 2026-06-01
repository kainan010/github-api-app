package com.naniak.githubapi.feature.repo_detail.presentation

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.naniak.githubapi.core.ui.components.ErrorMessage
import com.naniak.githubapi.core.ui.components.FullScreenLoading
import com.naniak.githubapi.core.ui.theme.AppColors
import com.naniak.githubapi.feature.repo_detail.domain.model.Repository
import org.koin.androidx.compose.koinViewModel
import androidx.compose.ui.tooling.preview.Preview


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RepoDetailScreen(
    onBackClick: () -> Unit,
    viewModel: RepoDetailViewModel = koinViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        TopAppBar(
            title = {
                Text(
                    text = when (val state = uiState) {
                        is RepoDetailUiState.Success -> state.repo.name
                        else -> "Repository"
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
            is RepoDetailUiState.Loading -> FullScreenLoading()
            is RepoDetailUiState.Error -> ErrorMessage(
                message = state.message,
                onRetry = { viewModel.loadRepoDetail() }
            )
            is RepoDetailUiState.Success -> RepoDetailContent(repo = state.repo)
        }
    }
}

@Composable
private fun RepoDetailContent(repo: Repository) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Repo Name Header with gradient
        Card(
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = AppColors.DarkSurface)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        Brush.horizontalGradient(
                            colors = listOf(
                                AppColors.NeonPurple.copy(alpha = 0.1f),
                                AppColors.ElectricCyan.copy(alpha = 0.1f)
                            )
                        )
                    )
                    .padding(24.dp)
            ) {
                Column {
                    Text(
                        text = repo.fullName,
                        style = MaterialTheme.typography.headlineSmall,
                        color = AppColors.ElectricCyan,
                        fontWeight = FontWeight.Bold
                    )
                    repo.description?.let { desc ->
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = desc,
                            style = MaterialTheme.typography.bodyLarge,
                            color = AppColors.TextSecondary
                        )
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        if (repo.isPrivate) {
                            Surface(
                                shape = RoundedCornerShape(8.dp),
                                color = AppColors.NeonRed.copy(alpha = 0.2f)
                            ) {
                                Text(
                                    text = "\uD83D\uDD12 Private",
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp),
                                    style = MaterialTheme.typography.labelMedium,
                                    color = AppColors.NeonRed
                                )
                            }
                        } else {
                            Surface(
                                shape = RoundedCornerShape(8.dp),
                                color = AppColors.MatrixGreen.copy(alpha = 0.2f)
                            ) {
                                Text(
                                    text = "\uD83D\uDD13 Public",
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp),
                                    style = MaterialTheme.typography.labelMedium,
                                    color = AppColors.MatrixGreen
                                )
                            }
                        }
                        if (repo.isFork) {
                            Surface(
                                shape = RoundedCornerShape(8.dp),
                                color = AppColors.NeonPurple.copy(alpha = 0.2f)
                            ) {
                                Text(
                                    text = "\uD83D\uDD31 Fork",
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp),
                                    style = MaterialTheme.typography.labelMedium,
                                    color = AppColors.NeonPurple
                                )
                            }
                        }
                    }
                }
            }
        }

        // Stats Cards
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            RepoStatCard(
                modifier = Modifier.weight(1f),
                icon = Icons.Default.Star,
                value = repo.stargazersCount.toString(),
                label = "Stars",
                color = AppColors.NeonYellow
            )
            RepoStatCard(
                modifier = Modifier.weight(1f),
                icon = Icons.Default.AccountTree,
                value = repo.forksCount.toString(),
                label = "Forks",
                color = AppColors.ElectricCyan
            )
            RepoStatCard(
                modifier = Modifier.weight(1f),
                icon = Icons.Default.Visibility,
                value = repo.watchersCount.toString(),
                label = "Watchers",
                color = AppColors.NeonPurple
            )
        }

        // Language Card
        repo.language?.let { lang ->
            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = AppColors.DarkSurface)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(12.dp)
                            .background(AppColors.MatrixGreen, CircleShape)
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Text(
                        text = "Language",
                        style = MaterialTheme.typography.bodyMedium,
                        color = AppColors.TextSecondary
                    )
                    Spacer(modifier = Modifier.weight(1f))
                    Text(
                        text = lang,
                        style = MaterialTheme.typography.titleMedium,
                        color = AppColors.MatrixGreen,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }
        }

        // Dates info
        Card(
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = AppColors.DarkSurface)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                repo.createdAt?.let {
                    DateInfoRow(label = "Created", date = it.take(10))
                }
                repo.updatedAt?.let {
                    DateInfoRow(label = "Last Updated", date = it.take(10))
                }
            }
        }
    }
}

@Composable
private fun RepoStatCard(
    modifier: Modifier = Modifier,
    icon: ImageVector,
    value: String,
    label: String,
    color: androidx.compose.ui.graphics.Color
) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = AppColors.DarkSurface),
        border = BorderStroke(0.5.dp, color.copy(alpha = 0.3f))
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = color,
                modifier = Modifier.size(28.dp)
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = value,
                style = MaterialTheme.typography.headlineSmall,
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
private fun DateInfoRow(label: String, date: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodyMedium,
            color = AppColors.TextSecondary
        )
        Text(
            text = date,
            style = MaterialTheme.typography.bodyMedium,
            color = AppColors.TextPrimary
        )
    }
}

@Preview(name = "Repo Detail - Cyberpunk", showBackground = true, backgroundColor = 0xFF0A0E1A)
@Composable
fun RepoDetailContentPreview() {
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
            RepoDetailContent(repo = mockRepo)
        }
    }
}
