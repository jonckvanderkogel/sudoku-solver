---
name: sudoku-solver-testing
description: Design and run Maven and JUnit Jupiter tests for Sudoku Solver behavior, including solution validity, backtracking, puzzle invariants, and immutable search branches.
---

# Sudoku Solver testing

## Maven and JUnit Jupiter

- Use JDK 27 and check the active JDK with `mvn -version`. If needed, set `JAVA_HOME` to a JDK 27 installation for the Maven invocation.
- Run `mvn -B test` from the repository root. Select a single test class with `-Dtest=TriangularSudokuTest` or the class relevant to the change. Check the reported test counts and failures. Surefire writes its reports to `target/surefire-reports/`.
- Keep tests under `src/test/kotlin/org/bullet/` in `*Test.kt` files. Use the existing JUnit Jupiter tests and assertions. Prefer small fixtures and direct assertions for the solver's pure behavior.

## Design and verification

- Inspect the existing coverage first. `TraditionalSudokuTest`, `HardestSudokuTest`, and `TriangularSudokuTest` assert fixture solutions through `SudokuSolver.solve()`. Add or extend a test for a concrete coverage gap. Capture a focused failing regression before changing behavior when practical. For a refactor, establish a passing baseline and rerun the affected tests with their behavior assertions intact.
- Exercise the normal solver entry point when verifying whole-puzzle behavior and use a representative fixture for each affected layout. The solution should assign each cell exactly once, preserve the givens, and contain each allowed digit exactly once in every group. Assert an exact assignment for a known solution when the fixture warrants it. For a puzzle that admits several solutions, assert validity unless a particular choice is part of the contract.
- For search changes, cover relevant cases such as a forced move, a wrong guess followed by a successful branch, and exhaustion when the solver exposes that outcome. For type or validation changes, exercise the owning constructor or factory and assert the concrete outcome for relevant boundary inputs. Use independent expected values and puzzle rules to check results.
- For immutable transitions, retain the input and relevant nested state. Assert the new state and check that advancing one branch leaves the original and a sibling branch unchanged. If a constructor accepts collections from callers, exercise the alias boundary by changing the original collection after construction and checking that the captured value stays stable.
- Run focused tests during implementation and run the full suite for changes to shared solving behavior. If a change materially affects the search algorithm's cost, compare the same representative puzzles before and after under comparable conditions before claiming a performance improvement.
