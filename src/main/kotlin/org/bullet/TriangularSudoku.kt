package org.bullet

import kotlinx.collections.immutable.persistentListOf
import kotlinx.collections.immutable.toImmutableList
import kotlinx.collections.immutable.toImmutableMap

class TriangularSudoku : Sudoku {
    override val cellMap: Map<Int, Cell> = (1..54).associateWith(::Cell).toImmutableMap()
    override val groupList: List<Group> = generateGroupings()

    private fun generateGroupings(): List<Group> {
        val horizontal = (1..54).asSequence().chunked(9)
        val trianglesAndDiagonals = sequenceOf(
            // Triangles
            persistentListOf(1, 2, 3, 4, 10, 11, 12, 13, 14),
            persistentListOf(5, 6, 7, 8, 9, 15, 16, 17, 24),
            persistentListOf(19, 20, 21, 22, 23, 28, 29, 30, 37),
            persistentListOf(18, 25, 26, 27, 32, 33, 34, 35, 36),
            persistentListOf(31, 38, 39, 40, 46, 47, 48, 49, 50),
            persistentListOf(41, 42, 43, 44, 45, 51, 52, 53, 54),

            // Forward-slash diagonals
            persistentListOf(28, 19, 20, 21, 10, 11, 2, 3, 1),
            persistentListOf(37, 29, 30, 22, 23, 12, 13, 4, 5),
            persistentListOf(46, 47, 38, 39, 31, 14, 15, 6, 7),
            persistentListOf(48, 49, 40, 41, 24, 16, 17, 8, 9),
            persistentListOf(50, 51, 42, 43, 32, 33, 25, 26, 18),
            persistentListOf(54, 52, 53, 44, 45, 34, 35, 36, 27),

            // Backslash diagonals
            persistentListOf(36, 35, 27, 26, 18, 17, 7, 8, 9),
            persistentListOf(45, 34, 33, 25, 24, 16, 15, 6, 5),
            persistentListOf(53, 44, 43, 32, 13, 14, 3, 4, 1),
            persistentListOf(54, 52, 51, 42, 41, 23, 11, 12, 2),
            persistentListOf(49, 50, 39, 40, 30, 31, 21, 22, 10),
            persistentListOf(46, 47, 48, 37, 38, 28, 29, 19, 20),
        )
        return (horizontal + trianglesAndDiagonals)
            .mapIndexed { index, ids -> Group(index + 1, getCellGrouping(ids)) }
            .toImmutableList()
    }

    override fun generateSetup(): List<Move> = persistentListOf(
        generateSetupMove(cellId = 1, value = 5),
        generateSetupMove(cellId = 4, value = 9),
        generateSetupMove(cellId = 7, value = 2),
        generateSetupMove(cellId = 8, value = 3),
        generateSetupMove(cellId = 10, value = 3),
        generateSetupMove(cellId = 12, value = 6),
        generateSetupMove(cellId = 16, value = 5),
        generateSetupMove(cellId = 19, value = 6),
        generateSetupMove(cellId = 24, value = 4),
        generateSetupMove(cellId = 26, value = 7),
        generateSetupMove(cellId = 28, value = 1),
        generateSetupMove(cellId = 29, value = 8),
        generateSetupMove(cellId = 35, value = 6),
        generateSetupMove(cellId = 37, value = 4),
        generateSetupMove(cellId = 38, value = 5),
        generateSetupMove(cellId = 39, value = 8),
        generateSetupMove(cellId = 42, value = 9),
        generateSetupMove(cellId = 46, value = 3),
        generateSetupMove(cellId = 50, value = 1),
        generateSetupMove(cellId = 52, value = 2),
    )
}
