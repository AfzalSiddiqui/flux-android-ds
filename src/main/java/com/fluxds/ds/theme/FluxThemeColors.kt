package com.fluxds.ds.theme

import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color

/**
 * 16 semantic color tokens for the Flux Design System.
 */
@Immutable
data class FluxThemeColors(
    // Brand
    val primary: Color,
    val secondary: Color,
    val accent: Color,
    // Surface
    val background: Color,
    val surface: Color,
    // Text
    val textPrimary: Color,
    val textSecondary: Color,
    // Semantic
    val success: Color,
    val warning: Color,
    val error: Color,
    // Border
    val border: Color,
    val divider: Color,
    // On-colors
    val onPrimary: Color,
    val onSecondary: Color,
    val onError: Color,
    // Overlay
    val overlay: Color
)
