package com.fluxds.ds.tokens

import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/**
 * 3 shadow elevation presets.
 */
object FluxShadow {

    data class ShadowConfig(
        val elevation: Dp,
        val blurRadius: Dp,
        val offsetY: Dp,
        val opacity: Float
    )

    val small = ShadowConfig(
        elevation = 2.dp,
        blurRadius = 4.dp,
        offsetY = 2.dp,
        opacity = 0.08f
    )

    val medium = ShadowConfig(
        elevation = 4.dp,
        blurRadius = 8.dp,
        offsetY = 4.dp,
        opacity = 0.12f
    )

    val large = ShadowConfig(
        elevation = 8.dp,
        blurRadius = 16.dp,
        offsetY = 8.dp,
        opacity = 0.16f
    )
}
