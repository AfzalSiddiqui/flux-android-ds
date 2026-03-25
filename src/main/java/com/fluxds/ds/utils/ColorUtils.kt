package com.fluxds.ds.utils

import androidx.compose.ui.graphics.Color

/**
 * Parse a hex color string to Compose Color.
 */
fun hexToColor(hex: String, alpha: Float = 1f): Color {
    val cleanHex = hex.removePrefix("#")
    val colorInt = cleanHex.toLong(16)
    return when (cleanHex.length) {
        6 -> Color(
            red = ((colorInt shr 16) and 0xFF) / 255f,
            green = ((colorInt shr 8) and 0xFF) / 255f,
            blue = (colorInt and 0xFF) / 255f,
            alpha = alpha
        )
        8 -> Color(
            red = ((colorInt shr 24) and 0xFF) / 255f,
            green = ((colorInt shr 16) and 0xFF) / 255f,
            blue = ((colorInt shr 8) and 0xFF) / 255f,
            alpha = (colorInt and 0xFF) / 255f
        )
        else -> Color.Black
    }
}
