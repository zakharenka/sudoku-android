package me.zakharenka.sudoku.ui.theme

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import me.zakharenka.sudoku.data.UiStyle
import me.zakharenka.sudoku.ui.sketch.SketchIcon

enum class AppIcon {
    UNDO,
    ERASE,
    NOTES,
    FAST_INPUT,
    HINT,
    PAUSE,
    PLAY,
    REFRESH,
    TROPHY,
    INFO,
    SETTINGS,
    CLOCK,
    CLOSE,
    LANGUAGE,
    HISTORY,
    EXPORT,
    IMPORT,
    CHECK,
}

private fun AppIcon.toSketchGlyph(): SketchIcon = when (this) {
    AppIcon.UNDO -> SketchIcon.UNDO
    AppIcon.ERASE -> SketchIcon.ERASE
    AppIcon.NOTES -> SketchIcon.NOTES
    AppIcon.FAST_INPUT -> SketchIcon.FAST_INPUT
    AppIcon.HINT -> SketchIcon.HINT
    AppIcon.PAUSE -> SketchIcon.PAUSE
    AppIcon.PLAY -> SketchIcon.PLAY
    AppIcon.REFRESH -> SketchIcon.REFRESH
    AppIcon.TROPHY -> SketchIcon.TROPHY
    AppIcon.INFO -> SketchIcon.INFO
    AppIcon.SETTINGS -> SketchIcon.SETTINGS
    AppIcon.CLOCK -> SketchIcon.CLOCK
    AppIcon.CLOSE -> SketchIcon.CLOSE
    AppIcon.LANGUAGE -> SketchIcon.LANGUAGE
    AppIcon.HISTORY -> SketchIcon.HISTORY
    AppIcon.EXPORT -> SketchIcon.EXPORT
    AppIcon.IMPORT -> SketchIcon.IMPORT
    AppIcon.CHECK -> SketchIcon.CHECK
}

@Composable
fun AppIcon(
    icon: AppIcon,
    tint: Color,
    modifier: Modifier = Modifier,
    strokeWidth: Dp = 1.8.dp,
) {
    val flat = SudokuTheme.style == UiStyle.FLAT
    SketchIcon(
        icon = icon.toSketchGlyph(),
        tint = tint,
        modifier = modifier,
        strokeWidth = strokeWidth,
        flat = flat,
    )
}
