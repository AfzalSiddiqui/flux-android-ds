package com.fluxds.ds.theme

import androidx.compose.ui.graphics.Color

/**
 * Default light and dark themes using system-style colors.
 */
object FluxDefaultTheme {

    val light = FluxThemeColors(
        primary = Color(0xFF007AFF),
        secondary = Color(0xFF1C2541),
        accent = Color(0xFF5BC0BE),
        background = Color(0xFFFFFFFF),
        surface = Color(0xFFF2F2F7),
        textPrimary = Color(0xFF000000),
        textSecondary = Color(0xFF3C3C43).copy(alpha = 0.6f),
        success = Color(0xFF34C759),
        warning = Color(0xFFFF9500),
        error = Color(0xFFFF3B30),
        border = Color(0xFF3C3C43).copy(alpha = 0.36f),
        divider = Color(0xFFC6C6C8),
        onPrimary = Color.White,
        onSecondary = Color.White,
        onError = Color.White,
        overlay = Color.Black.copy(alpha = 0.4f)
    )

    val dark = FluxThemeColors(
        primary = Color(0xFF0A84FF),
        secondary = Color(0xFF1C2541),
        accent = Color(0xFF5BC0BE),
        background = Color(0xFF000000),
        surface = Color(0xFF1C1C1E),
        textPrimary = Color(0xFFFFFFFF),
        textSecondary = Color(0xFFEBEBF5).copy(alpha = 0.6f),
        success = Color(0xFF30D158),
        warning = Color(0xFFFF9F0A),
        error = Color(0xFFFF453A),
        border = Color(0xFF545458).copy(alpha = 0.6f),
        divider = Color(0xFF38383A),
        onPrimary = Color.White,
        onSecondary = Color.White,
        onError = Color.White,
        overlay = Color.Black.copy(alpha = 0.4f)
    )
}
