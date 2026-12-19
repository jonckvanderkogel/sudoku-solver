package org.bullet

data class Cell(val id: Int) {
    init {
        require(id > 0) { "Cell IDs must be positive: $id" }
    }
}
