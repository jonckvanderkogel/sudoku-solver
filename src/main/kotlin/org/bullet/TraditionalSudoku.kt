package org.bullet

import kotlinx.collections.immutable.persistentListOf

import kotlinx.collections.immutable.toImmutableList
import kotlinx.collections.immutable.toImmutableMap

open class TraditionalSudoku : Sudoku {
    final override val cellMap: Map<Int, Cell> = (1..81).associateWith(::Cell).toImmutableMap()
    final override val groupList: List<Group> = generateGroupings()

    private fun generateGroupings(): List<Group> {
        val rows = (1..81).asSequence().chunked(9)
        val columns = (1..9).asSequence().map { column -> (column..81 step 9).toImmutableList() }
        val boxes = (0..8).asSequence().map { box ->
            val corner = 1 + (box / 3) * 27 + (box % 3) * 3
            (0..2).asSequence().flatMap { row ->
                val first = corner + row * 9
                (first..first + 2).asSequence()
            }.toImmutableList()
        }

        return (rows + columns + boxes)
            .mapIndexed { index, ids -> Group(index + 1, getCellGrouping(ids)) }
            .toImmutableList()
    }

    override fun generateSetup(): List<Move> = persistentListOf(
        generateSetupMove(cellId = 6, value = 7),
        generateSetupMove(cellId = 8, value = 1),
        generateSetupMove(cellId = 12, value = 8),
        generateSetupMove(cellId = 13, value = 2),
        generateSetupMove(cellId = 14, value = 1),
        generateSetupMove(cellId = 15, value = 5),
        generateSetupMove(cellId = 17, value = 7),
        generateSetupMove(cellId = 18, value = 9),
        generateSetupMove(cellId = 20, value = 4),
        generateSetupMove(cellId = 21, value = 7),
        generateSetupMove(cellId = 22, value = 9),
        generateSetupMove(cellId = 23, value = 3),
        generateSetupMove(cellId = 24, value = 8),
        generateSetupMove(cellId = 25, value = 2),
        generateSetupMove(cellId = 26, value = 5),
        generateSetupMove(cellId = 28, value = 8),
        generateSetupMove(cellId = 29, value = 7),
        generateSetupMove(cellId = 30, value = 6),
        generateSetupMove(cellId = 32, value = 5),
        generateSetupMove(cellId = 34, value = 3),
        generateSetupMove(cellId = 35, value = 9),
        generateSetupMove(cellId = 36, value = 2),
        generateSetupMove(cellId = 41, value = 6),
        generateSetupMove(cellId = 43, value = 5),
        generateSetupMove(cellId = 44, value = 8),
        generateSetupMove(cellId = 46, value = 9),
        generateSetupMove(cellId = 49, value = 8),
        generateSetupMove(cellId = 51, value = 3),
        generateSetupMove(cellId = 52, value = 7),
        generateSetupMove(cellId = 54, value = 1),
        generateSetupMove(cellId = 56, value = 2),
        generateSetupMove(cellId = 57, value = 9),
        generateSetupMove(cellId = 58, value = 5),
        generateSetupMove(cellId = 65, value = 6),
        generateSetupMove(cellId = 67, value = 3),
        generateSetupMove(cellId = 72, value = 5),
        generateSetupMove(cellId = 73, value = 5),
        generateSetupMove(cellId = 74, value = 8),
        generateSetupMove(cellId = 78, value = 4),
        generateSetupMove(cellId = 79, value = 6),
        generateSetupMove(cellId = 80, value = 2),
        generateSetupMove(cellId = 81, value = 7),
    )
}
