package me.zakharenka.sudoku.data

enum class ThemePalette(val key: String) {
    PAPER("paper"),
    OCEAN("ocean"),
    FOREST("forest"),
    ;

    companion object {
        fun fromKey(key: String?): ThemePalette =
            entries.firstOrNull { it.key == key } ?: PAPER
    }
}
