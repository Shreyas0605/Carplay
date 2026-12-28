package com.shilapi.xcertplay.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.unit.dp

/*
 * Glass look without live blur: translucent gradients and a lit edge over a soft backdrop.
 * Nothing is sampled or blurred per frame, so it stays cheap on head-unit GPUs and on Android 9.
 */

/** A frosted panel: translucent fill, brighter at the top, with a thin highlight around it. */
@Composable
fun Modifier.glass(shape: Shape): Modifier {
    val dark = MaterialTheme.colorScheme.surface.luminance() < 0.5f
    val fill = if (dark) {
        listOf(Color.White.copy(alpha = 0.13f), Color.White.copy(alpha = 0.06f))
    } else {
        listOf(Color.White.copy(alpha = 0.82f), Color.White.copy(alpha = 0.58f))
    }
    val edge = if (dark) {
        listOf(Color.White.copy(alpha = 0.34f), Color.White.copy(alpha = 0.06f))
    } else {
        listOf(Color.White, Color.Black.copy(alpha = 0.07f))
    }
    return background(Brush.verticalGradient(fill), shape)
        .border(1.dp, Brush.verticalGradient(edge), shape)
}

/** The colour wash behind the panels. Brushes are rebuilt only when the size changes. */
@Composable
fun Modifier.glassBackdrop(): Modifier {
    val base = MaterialTheme.colorScheme.surface
    val dark = base.luminance() < 0.5f
    val strength = if (dark) 0.34f else 0.26f
    return drawWithCache {
        val radius = maxOf(size.width, size.height, 1f) * 0.6f
        fun glow(color: Color, x: Float, y: Float) = Brush.radialGradient(
            listOf(color.copy(alpha = strength), Color.Transparent),
            center = Offset(size.width * x, size.height * y),
            radius = radius,
        )
        val glows = listOf(
            glow(Color(0xFF0A84FF), 0.05f, 0f),
            glow(Color(0xFFBF5AF2), 1f, 0.15f),
            glow(Color(0xFF30D5C8), 0.6f, 1.1f),
        )
        onDrawBehind {
            drawRect(base)
            glows.forEach { drawRect(it) }
        }
    }
}
