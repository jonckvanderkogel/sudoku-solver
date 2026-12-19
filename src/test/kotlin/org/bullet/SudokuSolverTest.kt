package org.bullet

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertInstanceOf
import org.junit.jupiter.api.Assertions.assertNull
import org.junit.jupiter.api.Assertions.assertThrows
import org.junit.jupiter.api.Test

class SudokuSolverTest {
    @Test
    fun `repeated givens cannot make an incomplete board look solved`() {
        val puzzle = object : TraditionalSudoku() {
            override fun generateSetup(): List<Move> =
                List(cellMap.size) { generateSetupMove(cellId = 1, value = 1) }
        }

        val solver = SudokuSolver(puzzle)
        assertInstanceOf(SolveResult.InvalidPuzzle::class.java, solver.solveResult())
        assertThrows(IllegalStateException::class.java) { solver.solve() }
    }

    @Test
    fun `backtracking retries a guess from its original board`() {
        val givens = (3..9).map { given(cellId = it, value = it) } + given(cellId = 10, value = 2)
        val puzzle = twoGroups(givens)
        val solver = SudokuSolver(puzzle)
        val moves = solver.solve()
        val byCell = moves.associateBy { it.cell }

        assertEquals(2, byCell.getValue(Cell(1)).value)
        assertEquals(1, byCell.getValue(Cell(2)).value)
        assertEquals(puzzle.cellMap.size, moves.size)
        assertEquals(puzzle.cellMap.values.toSet(), byCell.keys)
        assertEquals(givens, moves.filter { it.action == Action.GIVEN })
        puzzle.groupList.forEach { group ->
            assertEquals((1..9).toSet(), group.cells.map { byCell.getValue(it).value }.toSet())
        }
        assertEquals(moves, solver.solve())
    }

    @Test
    fun `a contradiction between groups can exhaust a valid puzzle`() {
        val firstGroupGivens = (listOf(1) + (3..9)).mapIndexed { index, cellId -> given(cellId, index + 1) }
        val secondGroupGivens = (10..17).map { given(cellId = it, value = it - 8) }
        val solver = SudokuSolver(twoGroups(firstGroupGivens + secondGroupGivens))

        assertEquals(SolveResult.Unsolvable, solver.solveResult())
    }

    @Test
    fun `conflicting givens in one group are invalid`() {
        val puzzle = twoGroups(listOf(given(cellId = 1, value = 5), given(cellId = 2, value = 5)))

        assertInstanceOf(SolveResult.InvalidPuzzle::class.java, SudokuSolver(puzzle).solveResult())
    }

    @Test
    fun `advancing a branch leaves the original and its sibling intact`() {
        val puzzle = Puzzle(twoGroups((3..9).map { given(cellId = it, value = it) }))
        val original = puzzle.initialState
        val first = original.play(Move(Action.GUESS, Cell(1), Digit(1)))
        val sibling = original.play(Move(Action.GUESS, Cell(1), Digit(2)))
        val advanced = first.play(Move(Action.FOLLOWS, Cell(2), Digit(2)))

        assertEquals(Digit(2), advanced.digitAt(Cell(2)))
        assertNull(original.digitAt(Cell(1)))
        assertEquals(Digit(1), first.digitAt(Cell(1)))
        assertNull(first.digitAt(Cell(2)))
        assertEquals(Digit(2), sibling.digitAt(Cell(1)))
        assertEquals(listOf(Digit(1)), puzzle.candidates(Cell(2), sibling))
    }

    @Test
    fun `a group snapshots caller-owned cells`() {
        val input = (1..9).map(::Cell).toMutableList()
        val group = Group(1, input)

        input.clear()

        assertEquals((1..9).map(::Cell), group.cells)
    }

    private fun given(cellId: Int, value: Int): Move = Move(Action.GIVEN, Cell(cellId), value)

    private fun twoGroups(givens: List<Move>): Sudoku = object : Sudoku {
        override val cellMap = (1..17).associateWith(::Cell)
        override val groupList = listOf(
            Group(1, getCellGrouping((1..9).toList())),
            Group(2, getCellGrouping(listOf(2) + (10..17))),
        )

        override fun generateSetup(): List<Move> = givens
    }
}
