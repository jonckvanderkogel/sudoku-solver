package org.bullet

import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.ImmutableMap
import kotlinx.collections.immutable.ImmutableSet
import kotlinx.collections.immutable.PersistentList
import kotlinx.collections.immutable.persistentHashMapOf
import kotlinx.collections.immutable.toImmutableList
import kotlinx.collections.immutable.toImmutableMap
import kotlinx.collections.immutable.toImmutableSet
import kotlinx.collections.immutable.toPersistentHashSet
import kotlinx.collections.immutable.toPersistentList

internal class Puzzle(sudoku: Sudoku) {
    private val groups = sudoku.groupList.toImmutableList()
    private val peers = indexPeers(sudoku.cellMap.toImmutableMap(), groups)
    val initialState = sudoku.generateSetup().toImmutableList().fold(SearchState.empty, ::applyGiven)
    val cellCount: Int get() = peers.size

    fun nextCell(state: SearchState): Cell {
        val nextGroup = groups.asSequence()
            .map { group -> OpenGroup(group, group.cells.count { it !in state }) }
            .filter { it.emptyCount > 0 }
            .minBy { it.emptyCount }
        return nextGroup.group.cells.first { it !in state }
    }

    fun candidates(cell: Cell, state: SearchState): PersistentList<Digit> {
        val used = peers.getValue(cell).asSequence().mapNotNull(state::digitAt).toPersistentHashSet()
        return Digit.all.asSequence().filterNot(used::contains).toPersistentList()
    }

    private fun applyGiven(state: SearchState, move: Move): SearchState {
        val cell = move.cell
        require(move.action == Action.GIVEN) { "Setup moves must be givens" }
        require(cell in peers) { "Given refers to unknown cell ${cell.id}" }
        require(cell !in state) { "Cell ${cell.id} has more than one given" }
        require(peers.getValue(cell).none { state.digitAt(it) == move.digit }) {
            "Given ${move.value} at cell ${cell.id} conflicts with another given"
        }
        return state.play(move)
    }

    private data class OpenGroup(val group: Group, val emptyCount: Int)
}

private fun indexPeers(
    cells: ImmutableMap<Int, Cell>,
    groups: ImmutableList<Group>,
): ImmutableMap<Cell, ImmutableSet<Cell>> {
    require(cells.isNotEmpty()) { "A puzzle must contain at least one group of cells" }
    require(cells.all { (id, cell) -> id == cell.id }) { "Cell map keys must match the cell IDs" }
    require(groups.all { group -> group.cells.all { cell -> cells[cell.id] == cell } }) {
        "Every group cell must belong to the puzzle layout"
    }

    return cells.values.fold(persistentHashMapOf()) { index, cell ->
        val neighbors = groups.asSequence()
            .filter { cell in it.cells }
            .flatMap { it.cells.asSequence() }
            .filter { it != cell }
            .toImmutableSet()
        require(neighbors.isNotEmpty()) { "Cell ${cell.id} belongs to no group" }
        index.putting(cell, neighbors)
    }
}
