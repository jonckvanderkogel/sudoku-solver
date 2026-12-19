package org.bullet

import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.PersistentMap
import kotlinx.collections.immutable.persistentMapOf
import kotlinx.collections.immutable.toImmutableList

internal class SearchState private constructor(private val moves: PersistentMap<Cell, Move>) {
    val size: Int get() = moves.size

    operator fun contains(cell: Cell): Boolean = cell in moves

    fun digitAt(cell: Cell): Digit? = moves[cell]?.digit

    fun play(move: Move): SearchState = SearchState(moves.putting(move.cell, move))

    fun movesInOrder(): ImmutableList<Move> = moves.values.toImmutableList()

    companion object {
        val empty = SearchState(persistentMapOf())
    }
}
