package me.zakharenka.sudoku.data

enum class UiStyle(val key: String) {
    SKETCH("sketch"),
    FLAT("flat"),
    ;

    companion object {
        fun fromKey(key: String?): UiStyle =
            entries.firstOrNull { it.key == key } ?: SKETCH
    }
}
