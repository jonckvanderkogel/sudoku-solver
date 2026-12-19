package org.bullet

import kotlinx.collections.immutable.toImmutableList

data class Digit(val value: Int) {
    init {
        require(value in 1..9) { "Sudoku digits must be in 1..9: $value" }
    }

    companion object {
        internal val all = (1..9).asSequence().map(::Digit).toImmutableList()
    }
}
