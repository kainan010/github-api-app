package com.naniak.githubapi.core.ui.theme

import androidx.compose.ui.graphics.Color

// Futuristic Cyberpunk Color Palette
object AppColors {
    // Backgrounds
    val DeepSpaceNavy = Color(0xFF0A0E1A)
    val DarkSurface = Color(0xFF121829)
    val ElevatedSurface = Color(0xFF1A2137)
    val CardSurface = Color(0xFF1E2642)

    // Primary Accents
    val ElectricCyan = Color(0xFF00E5FF)
    val ElectricCyanDim = Color(0xFF00B8D4)
    val ElectricCyanGlow = Color(0x3300E5FF) // 20% alpha

    // Secondary Accents
    val NeonPurple = Color(0xFF7C4DFF)
    val NeonPurpleDim = Color(0xFF651FFF)
    val NeonPurpleGlow = Color(0x337C4DFF)

    // Tertiary
    val MatrixGreen = Color(0xFF00E676)
    val MatrixGreenDim = Color(0xFF00C853)

    // Text
    val TextPrimary = Color(0xFFE8EAED)
    val TextSecondary = Color(0xFF9AA0A6)
    val TextTertiary = Color(0xFF5F6368)

    // Status
    val NeonRed = Color(0xFFFF5252)
    val NeonOrange = Color(0xFFFF6D00)
    val NeonYellow = Color(0xFFFFEA00)

    // Gradients (use these pairs)
    val GradientPurpleCyan = listOf(NeonPurple, ElectricCyan)
    val GradientCyanGreen = listOf(ElectricCyan, MatrixGreen)
}
