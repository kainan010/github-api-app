package com.naniak.githubapi.core.ui.theme

import android.app.Activity
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val FuturisticDarkColorScheme = darkColorScheme(
    primary = AppColors.ElectricCyan,
    onPrimary = AppColors.DeepSpaceNavy,
    primaryContainer = AppColors.ElectricCyanDim,
    onPrimaryContainer = AppColors.TextPrimary,
    secondary = AppColors.NeonPurple,
    onSecondary = AppColors.TextPrimary,
    secondaryContainer = AppColors.NeonPurpleDim,
    onSecondaryContainer = AppColors.TextPrimary,
    tertiary = AppColors.MatrixGreen,
    onTertiary = AppColors.DeepSpaceNavy,
    tertiaryContainer = AppColors.MatrixGreenDim,
    onTertiaryContainer = AppColors.TextPrimary,
    background = AppColors.DeepSpaceNavy,
    onBackground = AppColors.TextPrimary,
    surface = AppColors.DarkSurface,
    onSurface = AppColors.TextPrimary,
    surfaceVariant = AppColors.ElevatedSurface,
    onSurfaceVariant = AppColors.TextSecondary,
    error = AppColors.NeonRed,
    onError = AppColors.TextPrimary,
    outline = AppColors.TextTertiary,
    outlineVariant = AppColors.CardSurface
)

@Composable
fun GithubApiTheme(
    content: @Composable () -> Unit
) {
    val colorScheme = FuturisticDarkColorScheme
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = colorScheme.background.toArgb()
            window.navigationBarColor = colorScheme.background.toArgb()
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = false
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = AppTypography,
        content = content
    )
}
