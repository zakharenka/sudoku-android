package me.zakharenka.sudoku

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import me.zakharenka.sudoku.data.SettingsStore
import me.zakharenka.sudoku.data.ThemeMode
import me.zakharenka.sudoku.data.ThemePalette
import me.zakharenka.sudoku.data.UiStyle

/**
 * App-level appearance settings that are independent of the Sudoku game state.
 */
class AppSettingsViewModel(application: Application) : AndroidViewModel(application) {
    private val settings = SettingsStore(application)

    var themeMode by mutableStateOf(settings.themeMode)
        private set

    var themePalette by mutableStateOf(settings.themePalette)
        private set

    var uiStyle by mutableStateOf(settings.uiStyle)
        private set

    var straightGrid by mutableStateOf(settings.straightGrid)
        private set

    var sameHighlight by mutableStateOf(settings.sameHighlight)
        private set

    fun updateThemeMode(mode: ThemeMode) {
        themeMode = mode
        settings.themeMode = mode
    }

    fun updateThemePalette(palette: ThemePalette) {
        themePalette = palette
        settings.themePalette = palette
    }

    fun updateUiStyle(style: UiStyle) {
        uiStyle = style
        settings.uiStyle = style
    }

    fun updateStraightGrid(enabled: Boolean) {
        straightGrid = enabled
        settings.straightGrid = enabled
    }

    fun updateSameHighlight(enabled: Boolean) {
        sameHighlight = enabled
        settings.sameHighlight = enabled
    }
}
