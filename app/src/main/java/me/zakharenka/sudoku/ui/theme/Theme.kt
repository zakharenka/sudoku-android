package me.zakharenka.sudoku.ui.theme

import android.app.Activity
import android.content.Context
import android.content.ContextWrapper
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.text.font.FontFamily
import androidx.core.view.WindowCompat
import me.zakharenka.sudoku.data.ThemeMode
import me.zakharenka.sudoku.data.ThemePalette
import me.zakharenka.sudoku.data.UiStyle
import me.zakharenka.sudoku.ui.sketch.paperTexture
import me.zakharenka.sudoku.ui.sketch.sketchFill
import me.zakharenka.sudoku.ui.sketch.sketchLine
import me.zakharenka.sudoku.ui.sketch.sketchOval
import me.zakharenka.sudoku.ui.sketch.sketchRect

data class ThemeColors(
    val isDark: Boolean,
    val paper: Color,
    val paperAlt: Color,
    val paperSunken: Color,
    val ink: Color,
    val inkSoft: Color,
    val accent: Color,
    val accentSoft: Color,
    val accentWash: Color,
    val highlight: Color,
    val danger: Color,
    val dangerWash: Color,
    val success: Color,
    val shadow: Color,
    val gridLine: Color,
    val gridLineStrong: Color,
    val paperSpeckle: Color,
)

private data class PaletteColors(
    val light: ThemeColors,
    val dark: ThemeColors,
)

private val PaperLight = ThemeColors(
    isDark = false,
    paper = Color(0xFFF4EFE4),
    paperAlt = Color(0xFFFBF7EE),
    paperSunken = Color(0xFFEDE5D5),
    ink = Color(0xFF243447),
    inkSoft = Color(0xFF5E6B7A),
    accent = Color(0xFF1F6F9C),
    accentSoft = Color(0xFF4C9AC4),
    accentWash = Color(0xFFCFE7F2),
    highlight = Color(0xFFF2DFA8),
    danger = Color(0xFFB83A3A),
    dangerWash = Color(0xFFF4D2CE),
    success = Color(0xFF2F7D4E),
    shadow = Color(0x2E243447),
    gridLine = Color(0x59243447),
    gridLineStrong = Color(0xBF243447),
    paperSpeckle = Color(0x0D243447),
)

private val PaperDark = ThemeColors(
    isDark = true,
    paper = Color(0xFF14161A),
    paperAlt = Color(0xFF1B1E23),
    paperSunken = Color(0xFF0F1115),
    ink = Color(0xFFE9E4D8),
    inkSoft = Color(0xFFB0AA9E),
    accent = Color(0xFF7DD3FC),
    accentSoft = Color(0xFFA5E3FF),
    accentWash = Color(0xFF1E3A4A),
    highlight = Color(0xFF4A422A),
    danger = Color(0xFFF87171),
    dangerWash = Color(0xFF4A2528),
    success = Color(0xFF6EE7B7),
    shadow = Color(0x73000000),
    gridLine = Color(0x4DE9E4D8),
    gridLineStrong = Color(0xCCE9E4D8),
    paperSpeckle = Color(0x0DE9E4D8),
)

private val OceanLight = ThemeColors(
    isDark = false,
    paper = Color(0xFFE8F3F7),
    paperAlt = Color(0xFFF6FBFD),
    paperSunken = Color(0xFFD6E8F0),
    ink = Color(0xFF16324A),
    inkSoft = Color(0xFF48657C),
    accent = Color(0xFF0E6BA8),
    accentSoft = Color(0xFF3D94C9),
    accentWash = Color(0xFFC9E5F5),
    highlight = Color(0xFFF2DFA8),
    danger = Color(0xFFB83A3A),
    dangerWash = Color(0xFFF4D2CE),
    success = Color(0xFF1E7F5C),
    shadow = Color(0x2E16324A),
    gridLine = Color(0x5916324A),
    gridLineStrong = Color(0xBF16324A),
    paperSpeckle = Color(0x0D16324A),
)

private val OceanDark = ThemeColors(
    isDark = true,
    paper = Color(0xFF0D1B26),
    paperAlt = Color(0xFF132534),
    paperSunken = Color(0xFF09131C),
    ink = Color(0xFFE6F2F8),
    inkSoft = Color(0xFFA6BECD),
    accent = Color(0xFF5CC8FF),
    accentSoft = Color(0xFF9BDDFF),
    accentWash = Color(0xFF183C52),
    highlight = Color(0xFF4A422A),
    danger = Color(0xFFF87171),
    dangerWash = Color(0xFF4A2528),
    success = Color(0xFF6EE7B7),
    shadow = Color(0x73000000),
    gridLine = Color(0x4DE6F2F8),
    gridLineStrong = Color(0xCCE6F2F8),
    paperSpeckle = Color(0x0DE6F2F8),
)

private val ForestLight = ThemeColors(
    isDark = false,
    paper = Color(0xFFEFF3E7),
    paperAlt = Color(0xFFF9FBF3),
    paperSunken = Color(0xFFE1E9D4),
    ink = Color(0xFF1F3326),
    inkSoft = Color(0xFF546B5A),
    accent = Color(0xFF2D6A4F),
    accentSoft = Color(0xFF57A773),
    accentWash = Color(0xFFCDE8D4),
    highlight = Color(0xFFF2DFA8),
    danger = Color(0xFFB83A3A),
    dangerWash = Color(0xFFF4D2CE),
    success = Color(0xFF3F8F4F),
    shadow = Color(0x2E1F3326),
    gridLine = Color(0x591F3326),
    gridLineStrong = Color(0xBF1F3326),
    paperSpeckle = Color(0x0D1F3326),
)

private val ForestDark = ThemeColors(
    isDark = true,
    paper = Color(0xFF101711),
    paperAlt = Color(0xFF172117),
    paperSunken = Color(0xFF0B110C),
    ink = Color(0xFFE7F0E6),
    inkSoft = Color(0xFFAABFAF),
    accent = Color(0xFF7BD88F),
    accentSoft = Color(0xFFA8E6B3),
    accentWash = Color(0xFF1E3A28),
    highlight = Color(0xFF4A422A),
    danger = Color(0xFFF87171),
    dangerWash = Color(0xFF4A2528),
    success = Color(0xFF8CE99A),
    shadow = Color(0x73000000),
    gridLine = Color(0x4DE7F0E6),
    gridLineStrong = Color(0xCCE7F0E6),
    paperSpeckle = Color(0x0DE7F0E6),
)

private val Palettes = mapOf(
    ThemePalette.PAPER to PaletteColors(PaperLight, PaperDark),
    ThemePalette.OCEAN to PaletteColors(OceanLight, OceanDark),
    ThemePalette.FOREST to PaletteColors(ForestLight, ForestDark),
)

fun themeColors(palette: ThemePalette, dark: Boolean): ThemeColors {
    val colors = Palettes.getValue(palette)
    return if (dark) colors.dark else colors.light
}

interface ThemePainter {
    val usesSelectionHatch: Boolean

    fun background(scope: DrawScope, base: Color, speckle: Color, seed: Int)

    fun line(
        scope: DrawScope,
        start: Offset,
        end: Offset,
        color: Color,
        strokeWidth: Float,
        seed: Int,
        wobble: Float = 1.2f,
        passes: Int = 2,
        crisp: Boolean = false,
    )

    fun fill(
        scope: DrawScope,
        topLeft: Offset,
        size: Size,
        color: Color,
        seed: Int,
        wobble: Float = 1.4f,
        crisp: Boolean = false,
    )

    fun rect(
        scope: DrawScope,
        topLeft: Offset,
        size: Size,
        color: Color,
        strokeWidth: Float,
        seed: Int,
        wobble: Float = 1.2f,
        passes: Int = 2,
        crisp: Boolean = false,
    )

    fun oval(
        scope: DrawScope,
        center: Offset,
        radiusX: Float,
        radiusY: Float,
        color: Color,
        strokeWidth: Float,
        seed: Int,
        wobble: Float = 0.7f,
        crisp: Boolean = false,
    )
}

private object SketchPainter : ThemePainter {
    override val usesSelectionHatch: Boolean = true

    override fun background(scope: DrawScope, base: Color, speckle: Color, seed: Int) {
        with(scope) { paperTexture(base, speckle, seed) }
    }

    override fun line(
        scope: DrawScope,
        start: Offset,
        end: Offset,
        color: Color,
        strokeWidth: Float,
        seed: Int,
        wobble: Float,
        passes: Int,
        crisp: Boolean,
    ) {
        if (crisp) {
            scope.drawLine(color, start, end, strokeWidth)
        } else {
            scope.sketchLine(start, end, color, strokeWidth, seed, wobble, passes)
        }
    }

    override fun fill(
        scope: DrawScope,
        topLeft: Offset,
        size: Size,
        color: Color,
        seed: Int,
        wobble: Float,
        crisp: Boolean,
    ) {
        if (crisp) {
            scope.drawRect(color, topLeft, size)
        } else {
            scope.sketchFill(topLeft, size, color, seed, wobble)
        }
    }

    override fun rect(
        scope: DrawScope,
        topLeft: Offset,
        size: Size,
        color: Color,
        strokeWidth: Float,
        seed: Int,
        wobble: Float,
        passes: Int,
        crisp: Boolean,
    ) {
        if (crisp) {
            scope.drawRect(color, topLeft, size, style = Stroke(strokeWidth))
        } else {
            scope.sketchRect(topLeft, size, color, strokeWidth, seed, wobble, passes)
        }
    }

    override fun oval(
        scope: DrawScope,
        center: Offset,
        radiusX: Float,
        radiusY: Float,
        color: Color,
        strokeWidth: Float,
        seed: Int,
        wobble: Float,
        crisp: Boolean,
    ) {
        if (crisp) {
            scope.drawOval(
                color = color,
                topLeft = Offset(center.x - radiusX, center.y - radiusY),
                size = Size(radiusX * 2f, radiusY * 2f),
                style = Stroke(strokeWidth),
            )
        } else {
            scope.sketchOval(center, radiusX, radiusY, color, strokeWidth, seed, wobble)
        }
    }
}

private object FlatPainter : ThemePainter {
    override val usesSelectionHatch: Boolean = false

    override fun background(scope: DrawScope, base: Color, speckle: Color, seed: Int) {
        scope.drawRect(base)
    }

    override fun line(
        scope: DrawScope,
        start: Offset,
        end: Offset,
        color: Color,
        strokeWidth: Float,
        seed: Int,
        wobble: Float,
        passes: Int,
        crisp: Boolean,
    ) {
        scope.drawLine(color, start, end, strokeWidth, cap = StrokeCap.Butt)
    }

    override fun fill(
        scope: DrawScope,
        topLeft: Offset,
        size: Size,
        color: Color,
        seed: Int,
        wobble: Float,
        crisp: Boolean,
    ) {
        scope.drawRect(color, topLeft, size)
    }

    override fun rect(
        scope: DrawScope,
        topLeft: Offset,
        size: Size,
        color: Color,
        strokeWidth: Float,
        seed: Int,
        wobble: Float,
        passes: Int,
        crisp: Boolean,
    ) {
        scope.drawRect(color, topLeft, size, style = Stroke(strokeWidth))
    }

    override fun oval(
        scope: DrawScope,
        center: Offset,
        radiusX: Float,
        radiusY: Float,
        color: Color,
        strokeWidth: Float,
        seed: Int,
        wobble: Float,
        crisp: Boolean,
    ) {
        scope.drawOval(
            color = color,
            topLeft = Offset(center.x - radiusX, center.y - radiusY),
            size = Size(radiusX * 2f, radiusY * 2f),
            style = Stroke(strokeWidth),
        )
    }
}

private val LocalThemeColors = staticCompositionLocalOf { PaperLight }
private val LocalUiStyle = staticCompositionLocalOf { UiStyle.SKETCH }

object SudokuTheme {
    val colors: ThemeColors
        @Composable
        @ReadOnlyComposable
        get() = LocalThemeColors.current

    val style: UiStyle
        @Composable
        @ReadOnlyComposable
        get() = LocalUiStyle.current

    val font: FontFamily
        @Composable
        @ReadOnlyComposable
        get() = if (style == UiStyle.FLAT) FontFamily.SansSerif else HandFont

    /** Hand-written font kept for the large digits and their counters. */
    val numberFont: FontFamily
        @Composable
        @ReadOnlyComposable
        get() = HandFont

    val painter: ThemePainter
        @Composable
        @ReadOnlyComposable
        get() = if (style == UiStyle.FLAT) FlatPainter else SketchPainter
}

@Composable
fun SudokuTheme(
    themeMode: ThemeMode = ThemeMode.SYSTEM,
    palette: ThemePalette = ThemePalette.PAPER,
    style: UiStyle = UiStyle.SKETCH,
    content: @Composable () -> Unit,
) {
    val dark = when (themeMode) {
        ThemeMode.SYSTEM -> isSystemInDarkTheme()
        ThemeMode.LIGHT -> false
        ThemeMode.DARK -> true
    }
    val colors = themeColors(palette, dark)

    CompositionLocalProvider(
        LocalThemeColors provides colors,
        LocalUiStyle provides style,
    ) {
        ApplySystemBars()
        MaterialTheme(
            colorScheme = colors.toColorScheme(),
            content = content,
        )
    }
}

private fun ThemeColors.toColorScheme() = if (isDark) {
    darkColorScheme(
        primary = accent,
        onPrimary = paper,
        secondary = accentSoft,
        background = paper,
        onBackground = ink,
        surface = paperAlt,
        onSurface = ink,
        surfaceVariant = paperSunken,
        onSurfaceVariant = inkSoft,
        error = danger,
        onError = paper,
        outline = gridLineStrong,
    )
} else {
    lightColorScheme(
        primary = accent,
        onPrimary = paper,
        secondary = accentSoft,
        background = paper,
        onBackground = ink,
        surface = paperAlt,
        onSurface = ink,
        surfaceVariant = paperSunken,
        onSurfaceVariant = inkSoft,
        error = danger,
        onError = paper,
        outline = gridLineStrong,
    )
}

@Composable
private fun ApplySystemBars() {
    val colors = LocalThemeColors.current
    val view = LocalView.current
    val context = LocalContext.current

    if (view.isInEditMode) {
        return
    }

    SideEffect {
        val window = context.findActivity()?.window ?: return@SideEffect
        WindowCompat.getInsetsController(window, view).apply {
            isAppearanceLightStatusBars = !colors.isDark
            isAppearanceLightNavigationBars = !colors.isDark
        }
    }
}

private tailrec fun Context.findActivity(): Activity? = when (this) {
    is Activity -> this
    is ContextWrapper -> baseContext.findActivity()
    else -> null
}
