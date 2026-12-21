package com.music.bitchord.sol.theme

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

/** SØL's fixed monochrome palette; deliberately independent of artwork-derived colors. */
object SolColors {
    val Obsidian = Color(0xFF07080A)
    val Charcoal = Color(0xFF0E1014)
    val Surface = Color(0xFF15181E)
    val Glass = Color(0xD914171D)
    val GlassRaised = Color(0xE61B1F26)
    val Chrome = Color(0xFFBFC4CC)
    val Silver = Color(0xFFE7E9ED)
    val Muted = Color(0xFF858B95)
    val Hairline = Color.White.copy(alpha = 0.18f)
    val Specular = Color.White.copy(alpha = 0.12f)
}

val SolChromeBrush: Brush
    get() = Brush.linearGradient(
        listOf(Color(0xFF777E88), Color(0xFFF1F3F6), Color(0xFF858C96), Color(0xFFDDE0E5))
    )

val SolObsidianBrush: Brush
    get() = Brush.verticalGradient(listOf(SolColors.Surface, SolColors.Charcoal, SolColors.Obsidian))

/** Translucent surface with a restrained top-edge specular highlight. */
fun Modifier.solGlass(
    shape: RoundedCornerShape = RoundedCornerShape(24.dp),
    elevated: Boolean = false,
    borderAlpha: Float = 0.18f,
): Modifier = this
    .background(if (elevated) SolColors.GlassRaised else SolColors.Glass, shape)
    .border(1.dp, Color.White.copy(alpha = borderAlpha), shape)
    .drawWithContent {
        drawContent()
        drawLine(
            brush = Brush.horizontalGradient(listOf(Color.Transparent, SolColors.Specular, Color.Transparent)),
            start = Offset(size.width * 0.12f, 0.5f),
            end = Offset(size.width * 0.88f, 0.5f),
            strokeWidth = 1.dp.toPx(),
        )
    }

/** Apply only around SØL-owned surfaces; the rest of BitChord keeps its own theme. */
@Composable
fun SolTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = MaterialTheme.colorScheme.copy(
            primary = SolColors.Silver,
            onPrimary = SolColors.Obsidian,
            background = SolColors.Obsidian,
            onBackground = SolColors.Silver,
            surface = SolColors.Charcoal,
            onSurface = SolColors.Silver,
            surfaceVariant = SolColors.Surface,
            onSurfaceVariant = SolColors.Muted,
            outline = SolColors.Hairline,
        ),
        content = content,
    )
}
