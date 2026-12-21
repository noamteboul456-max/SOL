package com.music.bitchord.sol.lyrics

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.music.bitchord.sol.theme.SolColors

data class SolLyricWord(val text: String, val startMs: Long? = null, val endMs: Long? = null)
data class SolLyricLine(val words: List<SolLyricWord>, val startMs: Long, val endMs: Long? = null)

/** Adapts ordinary line-timed LRC data without inventing word timestamps. */
fun solLineFallback(lines: List<Pair<Long, String>>): List<SolLyricLine> =
    lines.mapIndexed { index, (start, text) ->
        SolLyricLine(
            words = listOf(SolLyricWord(text)),
            startMs = start,
            endMs = lines.getOrNull(index + 1)?.first,
        )
    }

/**
 * SØL lyric surface. Word timestamps drive word illumination; line-only data
 * falls back to a single illuminated line. Tapping any line seeks to its start.
 */
@Composable
fun SolLyricsView(
    lines: List<SolLyricLine>,
    positionMs: Long,
    artwork: Painter?,
    onSeek: (Long) -> Unit,
    modifier: Modifier = Modifier,
) {
    val listState = rememberLazyListState()
    val activeIndex = remember(lines, positionMs) {
        lines.indexOfLast { it.startMs <= positionMs }.coerceAtLeast(0)
    }
    LaunchedEffect(activeIndex) {
        if (lines.isNotEmpty()) listState.animateScrollToItem(activeIndex)
    }
    Box(modifier.fillMaxSize().background(SolColors.Obsidian)) {
        if (artwork != null) Image(
            painter = artwork,
            contentDescription = null,
            modifier = Modifier.fillMaxSize().blur(42.dp),
            alpha = 0.24f,
        )
        Box(Modifier.fillMaxSize().background(
            Brush.verticalGradient(listOf(Color(0xE607080A), Color(0xB807080A), Color(0xF507080A)))
        ))
        LazyColumn(
            state = listState,
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(horizontal = 28.dp, vertical = 150.dp),
        ) {
            itemsIndexed(lines) { index, line ->
                val activeLine = index == activeIndex
                Column(
                    Modifier.fillMaxWidth().padding(vertical = 13.dp)
                        .clickable { onSeek(line.startMs) }
                ) {
                    Row {
                        line.words.forEach { word ->
                            val hasWordTiming = word.startMs != null && word.endMs != null
                            val wordActive = activeLine && hasWordTiming &&
                                positionMs >= word.startMs!! && positionMs < word.endMs!!
                            val target = when {
                                wordActive -> SolColors.Silver
                                activeLine && !hasWordTiming -> SolColors.Silver
                                index < activeIndex -> SolColors.Muted.copy(alpha = 0.52f)
                                else -> SolColors.Muted.copy(alpha = 0.76f)
                            }
                            val animated by animateColorAsState(target, tween(180), label = "sol-lyric-word")
                            Text(
                                text = word.text,
                                color = animated,
                                fontSize = if (activeLine) 25.sp else 22.sp,
                                lineHeight = 33.sp,
                                fontWeight = if (wordActive || (activeLine && !hasWordTiming)) FontWeight.Medium else FontWeight.Normal,
                            )
                        }
                    }
                }
            }
        }
        Text(
            text = "SØL  /  LYRICS",
            modifier = Modifier.align(Alignment.TopStart).padding(start = 28.dp, top = 36.dp),
            color = SolColors.Muted,
            fontSize = 10.sp,
            letterSpacing = 2.sp,
            fontWeight = FontWeight.SemiBold,
        )
    }
}
