package org.bullet

import kotlinx.collections.immutable.persistentListOf

/*
 * According to https://gizmodo.com/can-you-solve-the-10-hardest-logic-puzzles-ever-created-1064112665
 * The below setup is the hardest sudoku ever created
 */
class HardestSudoku : TraditionalSudoku() {
    override fun generateSetup(): List<Move> = persistentListOf(
        generateSetupMove(cellId = 1, value = 8),
        generateSetupMove(cellId = 12, value = 3),
        generateSetupMove(cellId = 13, value = 6),
        generateSetupMove(cellId = 20, value = 7),
        generateSetupMove(cellId = 23, value = 9),
        generateSetupMove(cellId = 25, value = 2),
        generateSetupMove(cellId = 29, value = 5),
        generateSetupMove(cellId = 33, value = 7),
        generateSetupMove(cellId = 41, value = 4),
        generateSetupMove(cellId = 42, value = 5),
        generateSetupMove(cellId = 43, value = 7),
        generateSetupMove(cellId = 49, value = 1),
        generateSetupMove(cellId = 53, value = 3),
        generateSetupMove(cellId = 57, value = 1),
        generateSetupMove(cellId = 62, value = 6),
        generateSetupMove(cellId = 63, value = 8),
        generateSetupMove(cellId = 66, value = 8),
        generateSetupMove(cellId = 67, value = 5),
        generateSetupMove(cellId = 71, value = 1),
        generateSetupMove(cellId = 74, value = 9),
        generateSetupMove(cellId = 79, value = 4),
    )
}
