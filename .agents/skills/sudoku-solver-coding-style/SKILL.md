---
name: sudoku-solver-coding-style
description: Apply functional Kotlin, immutable state transitions, and type-safe domain modeling when implementing, refactoring, or reviewing Sudoku Solver production code.
---

# Sudoku Solver Kotlin coding style

## Make invalid states unrepresentable

- Give operations the narrowest type they can safely accept. Distinguish Sudoku digits from cell and group identifiers when they appear together. A digit can enforce the range `1..9`, while a cell's membership depends on the puzzle layout. Use constrained value types, enums, and sealed types supported by the Kotlin version in `pom.xml`.
- Validate at the construction boundary that owns the invariant. A layout can establish valid group membership, and a puzzle can establish that its givens belong to that layout and agree with one another. Hand consumers the validated value and make every construction path, including any generated `copy`, preserve its guarantees.
- Use explicit alternatives when they carry different data or permit different operations. If only a guess can be retried, give that state its own type and keep retry data there. When modeling solver outcomes, distinguish an invalid puzzle, an exhausted search, and a solution. Use null for simple absence where it has one clear meaning.
- Store each fact once and derive values such as completion or candidates from their authoritative state. Trace casts, `!!`, and repeated validation back to their producers and strengthen the type or construction boundary where possible. Use named arguments when several arguments share a type or their roles would otherwise be unclear.

## Immutable state transitions

- Use immutable values throughout production computations, including intermediate collections and search state. Use `val` and keep mutable collections, arrays, builders, and in-place updates out of the computation. A Kotlin read-only collection type or a shallow data-class copy can still expose mutable backing storage. Snapshot mutable inputs at the boundary and expose immutable values.
- Keep the puzzle layout and givens stable throughout a solve. Applying a move, rejecting a candidate, or backtracking produces the next state without modifying its input or any earlier or sibling branch. Replace only the changed values and their containing records. Share unchanged immutable values and reuse the original instance for a no-op where appropriate.
- Use collection transformations, folds, or recursion to carry state forward. Use persistent collections when needed to share structure efficiently. Keep a tail-recursive search driver in tail position when the design relies on it for stack safety.

## Functional composition

- Keep solver decisions and transformations pure. Candidate calculation, move selection, and backtracking should take explicit inputs and produce explicit results. Keep printing and logging at the calling boundary. Preserve intentional candidate and group tie-breaking when reorganizing a search.
- Give each function one responsibility at one level of abstraction. Let the search driver read in terms of solver decisions. Name meaningful transformations and intermediate values when traversal details or dense chains obscure the operation.
- Prefer straightforward Kotlin expressions, exhaustive `when` branches, and ordinary collection operations. Use `map` for a transformation whose result is consumed and `forEach` for effects. Use language features available to the configured build and keep any compiler or dependency changes tied to the task.
- Keep refactors focused on the changed path and preserve observable behavior. Verify solver changes with the [testing skill](../sudoku-solver-testing/SKILL.md).
