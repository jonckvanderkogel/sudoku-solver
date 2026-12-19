package org.bullet

data class Move(val action: Action, val cell: Cell, val digit: Digit) {
    constructor(action: Action, cell: Cell, value: Int) : this(action, cell, Digit(value))

    val value: Int get() = digit.value

    override fun toString(): String = "Move(action=$action, cell=$cell, value=$value)"
}
