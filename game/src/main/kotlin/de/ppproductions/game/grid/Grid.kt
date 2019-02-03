package de.ppproductions.game.grid

class Grid<T : Any>(val cols: Int, val rows: Int, init: () -> T) {
    val cells: Array<Cell<T>> = Array(cols * rows) { index ->
        Cell(Coordinate(index % cols, index / cols), init())
    }

    init {
        assignNeighbors()
    }


    fun assignNeighbors() = cells.forEach {
        it.neighbors[0] = (it.coordinate + Direction.up) in this
        it.neighbors[1] = (it.coordinate + Direction.right) in this
        it.neighbors[2] = (it.coordinate + Direction.down) in this
        it.neighbors[3] = (it.coordinate + Direction.left) in this
    }


    operator fun contains(position: Coordinate) =
            position.x in 0 until cols && position.y in 0 until rows


    operator fun get(pos: Coordinate): Cell<T> = cells[pos.y * cols + pos.x]


    fun getNeighbors(cell: Cell<T>): Map<Direction, Cell<T>> {
        val neighbors = mutableSetOf<Direction>()
        if (cell.up) neighbors.add(Direction.up)
        if (cell.right) neighbors.add(Direction.right)
        if (cell.down) neighbors.add(Direction.down)
        if (cell.left) neighbors.add(Direction.left)

        return neighbors.map { Pair(it, this[cell.coordinate + it]) }.toMap()
    }


    fun cellsUntilEdge(cell: Coordinate, direction: Direction): Int {
        return when (direction) {
            Direction.up -> cell.y
            Direction.down -> rows - 1 - cell.y
            Direction.left -> cell.x
            Direction.right -> cols - 1 - cell.x
            else -> 0
        }
    }


    data class Cell<T>(val coordinate: Coordinate, val data: T) {
        internal val neighbors: BooleanArray = BooleanArray(4)

        val up: Boolean get() = neighbors[0]
        val right: Boolean get() = neighbors[1]
        val down: Boolean get() = neighbors[2]
        val left: Boolean get() = neighbors[3]
    }
}


typealias Direction = Vector2Int
typealias Coordinate = Vector2Int
