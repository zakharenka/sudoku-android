package me.zakharenka.sudoku.data

import org.junit.Assert.assertEquals
import org.junit.Test

class ThemeSettingsTest {
    @Test
    fun themePaletteFallsBackToPaper() {
        assertEquals(ThemePalette.PAPER, ThemePalette.fromKey(null))
        assertEquals(ThemePalette.PAPER, ThemePalette.fromKey("unknown"))
        assertEquals(ThemePalette.OCEAN, ThemePalette.fromKey("ocean"))
        assertEquals(ThemePalette.FOREST, ThemePalette.fromKey("forest"))
    }

    @Test
    fun uiStyleFallsBackToSketch() {
        assertEquals(UiStyle.SKETCH, UiStyle.fromKey(null))
        assertEquals(UiStyle.SKETCH, UiStyle.fromKey("unknown"))
        assertEquals(UiStyle.FLAT, UiStyle.fromKey("flat"))
    }

    @Test
    fun themeModeKeepsExistingKeys() {
        assertEquals(ThemeMode.SYSTEM, ThemeMode.fromKey(null))
        assertEquals(ThemeMode.LIGHT, ThemeMode.fromKey("light"))
        assertEquals(ThemeMode.DARK, ThemeMode.fromKey("dark"))
    }
}
