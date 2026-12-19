package me.zakharenka.sudoku.ui.theme

import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.disabled
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import me.zakharenka.sudoku.data.UiStyle
import me.zakharenka.sudoku.ui.sketch.HandwrittenDigit
import me.zakharenka.sudoku.ui.sketch.SketchSpinner
import me.zakharenka.sudoku.ui.sketch.SketchSurface

@Composable
fun AppSurface(
    modifier: Modifier = Modifier,
    fill: Color,
    border: Color?,
    strokeWidth: Dp = 1.4.dp,
    seed: Int = 0,
    shadow: Color? = null,
    straight: Boolean = false,
    contentPadding: PaddingValues = PaddingValues(0.dp),
    contentAlignment: Alignment = Alignment.Center,
    content: @Composable BoxScope.() -> Unit,
) {
    if (SudokuTheme.style == UiStyle.SKETCH) {
        SketchSurface(
            modifier = modifier,
            fill = fill,
            border = border,
            strokeWidth = strokeWidth,
            seed = seed,
            shadow = shadow,
            straight = straight,
            contentPadding = contentPadding,
            contentAlignment = contentAlignment,
            content = content,
        )
        return
    }

    Box(
        modifier = modifier
            .drawBehind {
                val stroke = strokeWidth.toPx()
                drawRect(color = fill)
                if (border != null) {
                    val inset = stroke / 2f
                    drawRect(
                        color = border,
                        topLeft = Offset(inset, inset),
                        size = Size(
                            width = (size.width - stroke).coerceAtLeast(0f),
                            height = (size.height - stroke).coerceAtLeast(0f),
                        ),
                        style = Stroke(width = stroke),
                    )
                }
            }
            .padding(contentPadding),
        contentAlignment = contentAlignment,
        content = content,
    )
}

@Composable
fun AppButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    fill: Color,
    border: Color,
    active: Boolean = false,
    seed: Int = 0,
    contentPadding: PaddingValues = PaddingValues(horizontal = 10.dp, vertical = 8.dp),
    description: String? = null,
    content: @Composable BoxScope.() -> Unit,
) {
    val colors = SudokuTheme.colors
    val interaction = remember { MutableInteractionSource() }
    val pressed by interaction.collectIsPressedAsState()

    AppSurface(
        modifier = modifier
            .alpha(if (enabled) 1f else 0.38f)
            .then(
                if (description == null) {
                    Modifier
                } else {
                    Modifier.semantics {
                        contentDescription = description
                        if (!enabled) {
                            disabled()
                        }
                    }
                },
            )
            .clickable(
                enabled = enabled,
                interactionSource = interaction,
                indication = null,
                onClick = onClick,
            ),
        fill = if (active) colors.accentWash else fill,
        border = if (active) colors.accent else border,
        strokeWidth = if (active) 2.dp else 1.4.dp,
        seed = seed,
        shadow = if (pressed) null else colors.shadow,
        contentPadding = contentPadding,
        content = content,
    )
}

@Composable
fun AppSpinner(
    color: Color,
    modifier: Modifier = Modifier,
) {
    SketchSpinner(color = color, modifier = modifier)
}

@Composable
fun AppDigit(
    value: Int,
    color: Color,
    seed: Int,
    modifier: Modifier = Modifier,
    boxFraction: Float = 0.66f,
    fitToBounds: Boolean = false,
) {
    HandwrittenDigit(
        value = value,
        color = color,
        seed = seed,
        modifier = modifier,
        boxFraction = boxFraction,
        fitToBounds = fitToBounds,
    )
}
