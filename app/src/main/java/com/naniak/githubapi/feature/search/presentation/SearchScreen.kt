package com.naniak.githubapi.feature.search.presentation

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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.paging.LoadState
import androidx.paging.compose.LazyPagingItems
import androidx.paging.compose.collectAsLazyPagingItems
import coil.compose.AsyncImage
import com.naniak.githubapi.core.ui.components.ErrorMessage
import com.naniak.githubapi.core.ui.components.FullScreenLoading
import com.naniak.githubapi.core.ui.components.LoadingIndicator
import com.naniak.githubapi.core.ui.theme.AppColors
import com.naniak.githubapi.feature.search.domain.model.User
import org.koin.androidx.compose.koinViewModel
import androidx.compose.ui.tooling.preview.Preview


@Composable
fun SearchScreen(
    onUserClick: (String) -> Unit,
    viewModel: SearchViewModel? = null
) {
    if ((LocalInspectionMode.current || LocalView.current.isInEditMode) && viewModel == null) {
        IdleContent()
        return
    }
    val actualViewModel = viewModel ?: koinViewModel<SearchViewModel>()

    val query by actualViewModel.query.collectAsState()
    val uiState by actualViewModel.uiState.collectAsState()
    val pagingItems = actualViewModel.pagingData.collectAsLazyPagingItems()
    val focusManager = LocalFocusManager.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        // Header with gradient
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            AppColors.ElevatedSurface,
                            MaterialTheme.colorScheme.background
                        )
                    )
                )
                .padding(top = 48.dp, bottom = 16.dp)
                .padding(horizontal = 20.dp)
        ) {
            Column {
                Text(
                    text = "GitHub Explorer",
                    style = MaterialTheme.typography.headlineLarge,
                    color = AppColors.ElectricCyan,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Discover developers worldwide",
                    style = MaterialTheme.typography.bodyMedium,
                    color = AppColors.TextSecondary
                )
                Spacer(modifier = Modifier.height(16.dp))

                // Search Bar
                OutlinedTextField(
                    value = query,
                    onValueChange = { actualViewModel.onEvent(SearchEvent.OnQueryChange(it)) },
                    modifier = Modifier.fillMaxWidth(),
                    placeholder = {
                        Text(
                            "Search GitHub users...",
                            color = AppColors.TextTertiary
                        )
                    },
                    leadingIcon = {
                        Icon(
                            Icons.Default.Search,
                            contentDescription = "Search",
                            tint = AppColors.ElectricCyan
                        )
                    },
                    trailingIcon = {
                        if (query.isNotEmpty()) {
                            IconButton(
                                onClick = { actualViewModel.onEvent(SearchEvent.OnClearQuery) }
                            ) {
                                Icon(
                                    Icons.Default.Clear,
                                    contentDescription = "Clear",
                                    tint = AppColors.TextSecondary
                                )
                            }
                        }
                    },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
                    keyboardActions = KeyboardActions(
                        onSearch = {
                            focusManager.clearFocus()
                            actualViewModel.onEvent(SearchEvent.OnSearch)
                        }
                    ),
                    shape = RoundedCornerShape(16.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = AppColors.ElectricCyan,
                        unfocusedBorderColor = AppColors.CardSurface,
                        cursorColor = AppColors.ElectricCyan,
                        focusedTextColor = AppColors.TextPrimary,
                        unfocusedTextColor = AppColors.TextPrimary,
                        focusedContainerColor = AppColors.DarkSurface,
                        unfocusedContainerColor = AppColors.DarkSurface
                    )
                )
            }
        }

        // Content
        when {
            uiState is SearchUiState.Idle -> {
                IdleContent()
            }
            pagingItems.loadState.refresh is LoadState.Loading -> {
                FullScreenLoading()
            }
            pagingItems.loadState.refresh is LoadState.Error -> {
                val error = (pagingItems.loadState.refresh as LoadState.Error).error
                ErrorMessage(
                    message = error.localizedMessage ?: "Something went wrong",
                    onRetry = { pagingItems.retry() }
                )
            }
            pagingItems.itemCount == 0 && uiState is SearchUiState.Success -> {
                EmptyContent()
            }
            else -> {
                UserList(
                    pagingItems = pagingItems,
                    onUserClick = onUserClick
                )
            }
        }
    }
}

@Composable
private fun IdleContent() {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = "\uD83D\uDD0D",
                style = MaterialTheme.typography.displayLarge
            )
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = "Search for GitHub users",
                style = MaterialTheme.typography.titleMedium,
                color = AppColors.TextSecondary
            )
        }
    }
}

@Composable
private fun EmptyContent() {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = "\uD83D\uDE45",
                style = MaterialTheme.typography.displayLarge
            )
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = "No users found",
                style = MaterialTheme.typography.titleMedium,
                color = AppColors.TextSecondary
            )
        }
    }
}

@Composable
private fun UserList(
    pagingItems: LazyPagingItems<User>,
    onUserClick: (String) -> Unit
) {
    LazyColumn(
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(
            count = pagingItems.itemCount,
            key = { index -> pagingItems[index]?.id ?: index }
        ) { index ->
            pagingItems[index]?.let { user ->
                UserCard(
                    user = user,
                    onClick = { onUserClick(user.login) }
                )
            }
        }

        // Loading more indicator
        if (pagingItems.loadState.append is LoadState.Loading) {
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    contentAlignment = Alignment.Center
                ) {
                    LoadingIndicator()
                }
            }
        }

        // Append error
        if (pagingItems.loadState.append is LoadState.Error) {
            item {
                val error = (pagingItems.loadState.append as LoadState.Error).error
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = AppColors.NeonRed.copy(alpha = 0.1f)
                    ),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = error.localizedMessage ?: "Error loading more",
                            color = AppColors.NeonRed,
                            modifier = Modifier.weight(1f)
                        )
                        TextButton(onClick = { pagingItems.retry() }) {
                            Text("Retry", color = AppColors.ElectricCyan)
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun UserCard(
    user: User,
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
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Avatar with glow border
            Box(
                modifier = Modifier
                    .size(56.dp)
                    .border(
                        width = 2.dp,
                        brush = Brush.linearGradient(AppColors.GradientPurpleCyan),
                        shape = CircleShape
                    )
                    .padding(3.dp)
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

            Spacer(modifier = Modifier.width(16.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = user.login,
                    style = MaterialTheme.typography.titleMedium,
                    color = AppColors.TextPrimary,
                    fontWeight = FontWeight.SemiBold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = user.type,
                    style = MaterialTheme.typography.bodySmall,
                    color = AppColors.NeonPurple
                )
            }

            // Arrow icon
            Icon(
                imageVector = Icons.Default.Search,
                contentDescription = null,
                tint = AppColors.TextTertiary,
                modifier = Modifier.size(20.dp)
            )
        }
    }
}

@Preview(name = "User Card - Cyberpunk", showBackground = true, backgroundColor = 0xFF0A0E1A)
@Composable
fun UserCardPreview() {
    MaterialTheme {
        Box(
            modifier = Modifier
                .background(Color(0xFF0A0E1A))
                .padding(16.dp)
        ) {
            UserCard(
                user = User(
                    id = 1,
                    login = "kainan010",
                    avatarUrl = "",
                    type = "User",
                    htmlUrl = TODO()
                ),
                onClick = {}
            )
        }
    }
}

@Preview(name = "Search Idle - Cyberpunk", showBackground = true, backgroundColor = 0xFF0A0E1A)
@Composable
fun IdleContentPreview() {
    MaterialTheme {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(androidx.compose.ui.graphics.Color(0xFF0A0E1A))
        ) {
            IdleContent()
        }
    }
}

@Preview(name = "Search Empty - Cyberpunk", showBackground = true, backgroundColor = 0xFF0A0E1A)
@Composable
fun EmptyContentPreview() {
    MaterialTheme {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(androidx.compose.ui.graphics.Color(0xFF0A0E1A))
        ) {
            EmptyContent()
        }
    }
}
