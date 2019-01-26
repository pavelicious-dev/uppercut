package de.ppproductions.game.world

import de.ppproductions.engine.util.Vector2

class Cell<T : Any>(val x: Int, val y: Int) {
    lateinit var data: T
    lateinit var neighbors: Map<Vector2, Cell<T>>

    val topNeighbor: Cell<T>? by lazy { neighbors[Vector2.UP] }
    val rightNeighbor: Cell<T>? by lazy { neighbors[Vector2.RIGHT] }
    val bottomNeighbor: Cell<T>? by lazy { neighbors[Vector2.DOWN] }
    val leftNeighbor: Cell<T>? by lazy { neighbors[Vector2.LEFT] }

    fun directionTo(other: Cell<T>): Vector2 {
        return Vector2(other.x - x, other.y - y)
    }

    fun numberOfNeighborsInDirection(direction: Vector2): Int {
        var sum = 0
        var current = this

        do {
            val neighbor = current.neighbors[direction]
            if (neighbor != null) {
                current = neighbor
                sum++
            }
        } while (neighbor != null)

        return sum
    }

    companion object {
        val NEIGHBOR_SHIFT: Set<Vector2> = setOf(
                Vector2.UP,
                Vector2.RIGHT,
                Vector2.DOWN,
                Vector2.LEFT
        )
    }
}