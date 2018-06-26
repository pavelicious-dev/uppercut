package game.world

import game.util.Vector2

class Grid<T : Any>(val cols: Int, val rows: Int) {

    val cells: Array<Cell<T>> = Array(cols * rows, { index ->
        Cell<T>(x = index % rows, y = index / rows)
    })

    init {
        for (cell in cells) {
            cell.neighbors = Cell.NEIGHBOR_SHIFT.asSequence()
                    .map { it + Vector2(cell.x, cell.y) }
                    .filter { it.x in 0 until cols && it.y in 0 until rows }
                    .map { this@Grid[it.x, it.y] }
                    .toSet()
        }
    }

    operator fun get(x: Int, y: Int): Cell<T> {
        return cells[y * rows + x]
    }

    operator fun set(x: Int, y: Int, data: T) {
        cells[y * rows + x].data = data
    }

    val firstCol = cells.filter { it.x == 0 }
    val lastCol = cells.filter { it.x == cols - 1 }
    val firstRow = cells.filter { it.y == 0 }
    val lastRow = cells.filter { it.y == rows - 1 }
}