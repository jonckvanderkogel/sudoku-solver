package org.bullet

import kotlinx.collections.immutable.toImmutableList

interface Sudoku {
    val cellMap: Map<Int, Cell>
    val groupList: List<Group>

    fun generateSetup(): List<Move>

    fun getCellGrouping(ids: List<Int>): List<Cell> = ids.asSequence().map(::requireCell).toImmutableList()

    fun generateSetupMove(cellId: Int, value: Int): Move = Move(Action.GIVEN, requireCell(cellId), value)

    private fun requireCell(id: Int): Cell = requireNotNull(cellMap[id]) {
        "Cell $id is outside the puzzle layout"
    }
}
