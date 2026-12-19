package org.bullet

import kotlinx.collections.immutable.ImmutableList

sealed interface SolveResult {
    data class Solved(val moves: ImmutableList<Move>) : SolveResult
    data class InvalidPuzzle(val reason: String) : SolveResult
    data object Unsolvable : SolveResult
}
