package com.fluxds.ds.theme

import androidx.compose.ui.graphics.Color

/**
 * Custom dark brand theme with purple primary.
 */
object FluxDarkBrandTheme {

    val colors = FluxThemeColors(
        primary = Color(0xFF6C63FF),
        secondary = Color(0xFF2D2B55),
        accent = Color(0xFFF78166),
        background = Color(0xFF1A1A2E),
        surface = Color(0xFF16213E),
        textPrimary = Color.White,
        textSecondary = Color.White.copy(alpha = 0.7f),
        success = Color(0xFF00C897),
        warning = Color(0xFFFFB347),
        error = Color(0xFFFF6B6B),
        border = Color.White.copy(alpha = 0.15f),
        divider = Color.White.copy(alpha = 0.1f),
        onPrimary = Color.White,
        onSecondary = Color.White,
        onError = Color.White,
        overlay = Color.Black.copy(alpha = 0.5f)
    )
}
