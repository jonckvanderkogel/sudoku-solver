package org.bullet

import kotlinx.collections.immutable.PersistentList
import kotlinx.collections.immutable.persistentListOf

fun main() {
    val moves = SudokuSolver(TriangularSudoku()).solve()
    moves.sortedBy { it.cell.id }.forEach(::println)
}

class SudokuSolver(private val sudoku: Sudoku) {
    fun solve(): List<Move> = when (val result = solveResult()) {
        is SolveResult.Solved -> result.moves
        is SolveResult.InvalidPuzzle -> throw IllegalStateException("Invalid sudoku: ${result.reason}")
        SolveResult.Unsolvable -> throw IllegalStateException("Impossible sudoku. Did you set up the playing field correctly?")
    }

    fun solveResult(): SolveResult {
        val puzzle = try {
            Puzzle(sudoku)
        } catch (invalid: IllegalArgumentException) {
            return SolveResult.InvalidPuzzle(invalid.message ?: "Invalid puzzle")
        }
        return search(puzzle, puzzle.initialState, persistentListOf())
    }

    private tailrec fun search(puzzle: Puzzle, state: SearchState, pending: PersistentList<Choice>): SolveResult {
        if (state.size == puzzle.cellCount) return SolveResult.Solved(state.movesInOrder())

        val cell = puzzle.nextCell(state)
        val choice = Choice.from(state, cell, puzzle.candidates(cell, state))
        val attempt = choice ?: pending.lastOrNull() ?: return SolveResult.Unsolvable
        val earlierChoices = if (choice == null) pending.removingAt(pending.lastIndex) else pending
        val nextChoices = attempt.retry()?.let(earlierChoices::adding) ?: earlierChoices

        return search(puzzle, attempt.play(), nextChoices)
    }

    private data class Choice(
        val before: SearchState,
        val cell: Cell,
        val digit: Digit,
        val remaining: PersistentList<Digit>,
    ) {
        fun play(): SearchState {
            val action = if (remaining.isEmpty()) Action.FOLLOWS else Action.GUESS
            return before.play(Move(action, cell, digit))
        }

        fun retry(): Choice? = from(before, cell, remaining)

        companion object {
            fun from(state: SearchState, cell: Cell, digits: PersistentList<Digit>): Choice? =
                digits.firstOrNull()?.let { Choice(state, cell, it, digits.removingAt(0)) }
        }
    }
}
