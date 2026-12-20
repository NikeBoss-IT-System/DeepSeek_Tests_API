package com.aistyle.switch.ui

import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import com.aistyle.switch.AnimStyle
import com.aistyle.switch.ThemeSpec
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

@Composable
fun BrandAnimation(theme: ThemeSpec, modifier: Modifier = Modifier) {
    val infinite = rememberInfiniteTransition(label = "brand")
    val t by infinite.animateFloat(
        initialValue = 0f, targetValue = 1f,
        animationSpec = infiniteRepeatable(tween(2600, easing = LinearEasing), RepeatMode.Restart),
        label = "t"
    )
    val pulse by infinite.animateFloat(
        initialValue = 0.85f, targetValue = 1.15f,
        animationSpec = infiniteRepeatable(tween(1200, easing = FastOutSlowInEasing), RepeatMode.Reverse),
        label = "pulse"
    )

    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        val cx = w / 2f
        val cy = h / 2f
        val base = minOf(w, h)

        when (theme.animationStyle) {
            AnimStyle.WAVES -> {
                for (i in 0..5) {
                    val phase = (t + i / 6f) % 1f
                    val radius = base * (0.15f + phase * 0.6f)
                    val alpha = (1f - phase).coerceIn(0f, 1f)
                    drawCircle(
                        brush = Brush.radialGradient(
                            listOf(theme.primary.copy(alpha = alpha * .8f), theme.secondary.copy(alpha = 0f)),
                            center = Offset(cx, cy), radius = radius
                        ),
                        radius = radius,
                        center = Offset(cx, cy),
                        style = Stroke(width = 3f)
                    )
                }
                drawCircle(
                    brush = Brush.radialGradient(listOf(theme.primary, theme.secondary), center = Offset(cx, cy), radius = base * 0.18f),
                    radius = base * 0.14f * pulse, center = Offset(cx, cy)
                )
            }
            AnimStyle.ORB -> {
                val orbit = base * 0.22f
                for (i in 0..2) {
                    val ang = (t * 2 * PI + i * 2 * PI / 3).toFloat()
                    val ox = cx + cos(ang) * orbit
                    val oy = cy + sin(ang) * orbit
                    drawCircle(
                        brush = Brush.radialGradient(listOf(theme.primary, theme.secondary.copy(alpha = 0f)), center = Offset(ox, oy), radius = base * 0.18f),
                        radius = base * 0.15f, center = Offset(ox, oy)
                    )
                }
                drawCircle(color = theme.accent.copy(alpha = .9f), radius = base * 0.08f * pulse, center = Offset(cx, cy))
            }
            AnimStyle.GRADIENT -> {
                val offset = (t * w * 2) - w
                drawRect(
                    brush = Brush.linearGradient(
                        colors = listOf(theme.primary, theme.secondary, theme.accent, theme.primary),
                        start = Offset(offset, 0f), end = Offset(offset + w, h.toFloat())
                    )
                )
                drawCircle(color = theme.background.copy(alpha = .6f), radius = base * 0.22f * pulse, center = Offset(cx, cy))
            }
            AnimStyle.PARTICLES -> {
                val count = 26
                for (i in 0 until count) {
                    val ang = (i * 2 * PI / count + t * 2 * PI).toFloat()
                    val r = base * (0.15f + 0.35f * ((i % 5) / 5f))
                    val px = cx + cos(ang) * r
                    val py = cy + sin(ang) * r
                    drawCircle(
                        color = if (i % 2 == 0) theme.primary else theme.secondary,
                        radius = (base * 0.012f) * (0.6f + pulse * 0.5f), center = Offset(px, py)
                    )
                }
                drawCircle(color = theme.accent, radius = base * 0.09f * pulse, center = Offset(cx, cy))
            }
            AnimStyle.PULSE -> {
                val r = base * (0.18f * pulse)
                drawCircle(
                    brush = Brush.radialGradient(listOf(theme.primary, theme.secondary.copy(alpha = .1f)), center = Offset(cx, cy), radius = r * 1.6f),
                    radius = r, center = Offset(cx, cy)
                )
                drawCircle(color = theme.accent.copy(alpha = .8f), radius = r * 0.45f, center = Offset(cx, cy), style = Stroke(width = 4f))
            }
        }
    }
}
