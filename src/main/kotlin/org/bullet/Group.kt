package org.bullet

import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.toImmutableList
import kotlinx.collections.immutable.toPersistentHashSet

data class Group(val id: Int, val cells: ImmutableList<Cell>) {
    constructor(id: Int, cells: List<Cell>) : this(id, cells.toImmutableList())

    init {
        require(cells.size == GROUP_SIZE && cells.toPersistentHashSet().size == GROUP_SIZE) {
            "Group $id must contain $GROUP_SIZE distinct cells"
        }
    }

    companion object {
        const val GROUP_SIZE = 9
    }
}
