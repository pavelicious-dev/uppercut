package game.world

class Cell<T : Any>(val x: Int, val y: Int) {
    lateinit var data: T
    lateinit var neighbors: Set<Cell<T>>

    companion object {
        val NEIGHBOR_SHIFT: Set<Pair<Int, Int>> = setOf(
                Pair(0, -1),
                Pair(1, 0),
                Pair(0, 1),
                Pair(-1, 0)
        )
    }
}