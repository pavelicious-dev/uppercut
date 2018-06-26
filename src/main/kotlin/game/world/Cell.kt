package game.world

import game.util.Vector2

class Cell<T : Any>(val x: Int, val y: Int) {
    lateinit var data: T
    lateinit var neighbors: Set<Cell<T>>

    companion object {
        val NEIGHBOR_SHIFT: Set<Vector2> = setOf(
                Vector2.UP,
                Vector2.RIGHT,
                Vector2.DOWN,
                Vector2.LEFT
        )
    }
}