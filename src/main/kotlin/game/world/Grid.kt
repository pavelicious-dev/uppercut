package game.world

class Grid<T : Any>(val cols: Int, val rows: Int) {

    val cells: Array<Cell<T>> = Array(cols * rows, { index ->
        Cell<T>(x = index % rows, y = index / rows)
    })

    init {
        for (cell in cells) {
            cell.neighbors = Cell.NEIGHBOR_SHIFT.asSequence()
                    .map { Pair(cell.x + it.first, cell.y + it.second) }
                    .filter { it.first in 0 until cols && it.second in 0 until rows }
                    .map { this@Grid[it.first, it.second] }
                    .toSet()
        }
    }

    operator fun get(x: Int, y: Int): Cell<T> {
        return cells[y * rows + x]
    }

    operator fun set(x: Int, y: Int, data: T) {
        cells[y * rows + x].data = data
    }
}