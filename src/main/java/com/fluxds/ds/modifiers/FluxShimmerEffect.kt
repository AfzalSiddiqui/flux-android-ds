package com.fluxds.ds.modifiers

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import com.fluxds.ds.theme.FluxColors
import com.fluxds.ds.tokens.FluxOpacity
import com.fluxds.ds.tokens.FluxRadius

/**
 * Animated gradient sweep shimmer for skeleton loading states.
 * 1.5s linear loop, left-to-right gradient sweep.
 */
@Composable
fun FluxShimmerEffect(
    modifier: Modifier = Modifier,
    active: Boolean = true,
    cornerRadius: Dp = FluxRadius.sm,
    content: @Composable () -> Unit
) {
    if (!active) {
        content()
        return
    }

    val colors = FluxColors.current
    val transition = rememberInfiniteTransition(label = "shimmer")
    val translateAnim by transition.animateFloat(
        initialValue = -200f,
        targetValue = 200f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1500, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "shimmerTranslate"
    )

    val shimmerBrush = Brush.linearGradient(
        colors = listOf(
            colors.border.copy(alpha = FluxOpacity.muted),
            colors.surface.copy(alpha = 0.6f),
            colors.border.copy(alpha = FluxOpacity.muted)
        ),
        start = Offset(translateAnim, 0f),
        end = Offset(translateAnim + 200f, 0f)
    )

    Box(
        modifier = modifier
            .clip(RoundedCornerShape(cornerRadius))
            .background(shimmerBrush)
    ) {
        Box(modifier = Modifier.background(Color.Transparent)) {
            content()
        }
    }
}
