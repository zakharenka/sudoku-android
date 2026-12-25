package me.zakharenka.sudoku.data

import android.content.Context
import androidx.core.content.edit

/**
 * Only global settings live in SharedPreferences. Records, the current game and
 * the history are stored in sudoku_data.json by [SudokuDataStore].
 */
class SettingsStore(context: Context) {
    private val preferences = context.getSharedPreferences(PREFERENCES, Context.MODE_PRIVATE)

    var notesMode: Boolean
        get() = preferences.getBoolean(NOTES_MODE_KEY, false)
        set(value) {
            preferences.edit { putBoolean(NOTES_MODE_KEY, value) }
        }

    var autoNotesAfterEntry: Boolean
        get() = preferences.getBoolean(AUTO_NOTES_AFTER_ENTRY_KEY, false)
        set(value) {
            preferences.edit { putBoolean(AUTO_NOTES_AFTER_ENTRY_KEY, value) }
        }

    var fastInput: Boolean
        get() = preferences.getBoolean(FAST_INPUT_KEY, false)
        set(value) {
            preferences.edit { putBoolean(FAST_INPUT_KEY, value) }
        }

    var themeMode: ThemeMode
        get() = ThemeMode.fromKey(preferences.getString(THEME_MODE_KEY, null))
        set(value) {
            preferences.edit { putString(THEME_MODE_KEY, value.key) }
        }

    var themePalette: ThemePalette
        get() = ThemePalette.fromKey(preferences.getString(THEME_PALETTE_KEY, null))
        set(value) {
            preferences.edit { putString(THEME_PALETTE_KEY, value.key) }
        }

    var uiStyle: UiStyle
        get() = UiStyle.fromKey(preferences.getString(UI_STYLE_KEY, null))
        set(value) {
            preferences.edit { putString(UI_STYLE_KEY, value.key) }
        }

    var straightGrid: Boolean
        get() = preferences.getBoolean(STRAIGHT_GRID_KEY, true)
        set(value) {
            preferences.edit { putBoolean(STRAIGHT_GRID_KEY, value) }
        }

    var sameHighlight: Boolean
        get() = preferences.getBoolean(SAME_HIGHLIGHT_KEY, true)
        set(value) {
            preferences.edit { putBoolean(SAME_HIGHLIGHT_KEY, value) }
        }

    var showErrors: Boolean
        get() = preferences.getBoolean(SHOW_ERRORS_KEY, true)
        set(value) {
            preferences.edit { putBoolean(SHOW_ERRORS_KEY, value) }
        }

    private companion object {
        const val PREFERENCES = "sudoku"
        const val NOTES_MODE_KEY = "notes_mode"
        const val AUTO_NOTES_AFTER_ENTRY_KEY = "auto_notes_after_entry"
        const val FAST_INPUT_KEY = "fast_input"
        const val THEME_MODE_KEY = "theme_mode"
        const val THEME_PALETTE_KEY = "theme_palette"
        const val UI_STYLE_KEY = "ui_style"
        const val STRAIGHT_GRID_KEY = "straight_grid"
        const val SAME_HIGHLIGHT_KEY = "same_highlight"
        const val SHOW_ERRORS_KEY = "show_errors"
    }
}
