# sudoku-solver
A sudoku solver in Kotlin using tail recursion.

## Build and test

Use JDK 27 and Maven 3.9 or later. Maven builds the solver with Kotlin 2.5.0.

```sh
mvn -B clean verify
```

# Background
My son and I were doing puzzles together and we ran into this particularly difficult triangular sudoku puzzle:
![image](https://user-images.githubusercontent.com/13097206/80927138-f51d3200-8d9b-11ea-859d-5107a2867dd1.png)

At first we tried to manually solve it but soon we found out that to solve this you need to maintain a lot of administration of all the things you tried and had to discard. My son lost interest but since I was studying Kotlin at the time I thought it would be fun to write a program that would solve sudokus in general using Kotlin.

# Solution strategy
## Setup
The sudoku is as any other except the grouping here is triangular rather than in squares for a regular sudoku. But the basic idea is the same: you have groups of cells, rows and columns each of which can only contain the number 1-9 once. The numbering of the cells is from top to bottom, left to right, starting with the very top cell as index 1, the row below that the left-most cell has index 2, one to the right 3 and so forth. In the picture above you can see the index numbers of the cells at the edges. Please ignore the filled in numbers, these are the remainders of our manual efforts.

Now that the cells are numbered, we now need to put them in groups. In this case every "large" triangle forms a group, every horizontal row forms a group (and a triangle that sticks out to the top or bottom of it is also part of this group), every left-angled vertical column (again with small triangles sticking out to the side of a column are also part of this group) and every right-angled vertical column (again with the sticking out triangles being part of this group) is a group. Every group consists of 9 cells. A cell is therefore part of multiple groups (In a generic sudoku this would translate to every large square forming a group, every row a group and every column a group). The triangular layout is defined in [TriangularSudoku.kt](src/main/kotlin/org/bullet/TriangularSudoku.kt).

## Solving

The solver selects the group with the fewest unfilled cells, then picks the first unfilled cell in that group. It tries the digits that are still available across every group containing that cell. A single candidate is a forced move. When there are several candidates, the solver saves the current board and the remaining candidates before trying the first one.

If the next cell has no available digit, the solver resumes from the most recent saved board and tries its next candidate. Each move creates a new board state, so backtracking can reuse an earlier state directly.

To solve a different puzzle, replace the cell ID and digit pairs in `generateSetup()`. See [TraditionalSudoku.kt](src/main/kotlin/org/bullet/TraditionalSudoku.kt) for a standard grid. Use `SudokuSolver.solveResult()` when you need to distinguish a solution, invalid givens or layout, and a valid puzzle with no solution.
