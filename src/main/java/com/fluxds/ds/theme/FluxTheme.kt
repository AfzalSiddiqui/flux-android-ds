package com.fluxds.ds.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.staticCompositionLocalOf

/**
 * Color scheme preference options.
 */
enum class ColorSchemePreference {
    System, Light, Dark
}

/**
 * Theme configuration holding light and dark color sets.
 */
data class FluxThemeConfig(
    val light: FluxThemeColors = FluxDefaultTheme.light,
    val dark: FluxThemeColors = FluxDefaultTheme.dark
)

/**
 * State holder for runtime theme management.
 */
class FluxThemeState(
    initialPreference: ColorSchemePreference = ColorSchemePreference.System,
    initialConfig: FluxThemeConfig = FluxThemeConfig()
) {
    var colorSchemePreference by mutableStateOf(initialPreference)
    var themeConfig by mutableStateOf(initialConfig)
}

val LocalFluxColors = staticCompositionLocalOf { FluxDefaultTheme.light }
val LocalFluxThemeState = staticCompositionLocalOf { FluxThemeState() }

/**
 * Flux theme provider. Wrap your app with this composable.
 */
@Composable
fun FluxTheme(
    state: FluxThemeState = remember { FluxThemeState() },
    content: @Composable () -> Unit
) {
    val isSystemDark = isSystemInDarkTheme()

    val isDark = when (state.colorSchemePreference) {
        ColorSchemePreference.System -> isSystemDark
        ColorSchemePreference.Light -> false
        ColorSchemePreference.Dark -> true
    }

    val colors = if (isDark) state.themeConfig.dark else state.themeConfig.light

    CompositionLocalProvider(
        LocalFluxColors provides colors,
        LocalFluxThemeState provides state
    ) {
        content()
    }
}

/**
 * Access current Flux theme colors.
 */
object FluxColors {
    val current: FluxThemeColors
        @Composable
        @ReadOnlyComposable
        get() = LocalFluxColors.current
}
