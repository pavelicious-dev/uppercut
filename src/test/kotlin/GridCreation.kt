import game.util.Vector2
import game.world.Grid
import kotlin.test.Test
import kotlin.test.assertEquals

internal class Grids {

    @Test
    fun `of size (cols, rows) initialize cols * rows cells`() {
        val grid = Grid<Int>(100, 100)
        assertEquals(10000, grid.cells.size)

        println("rows:${grid.rows}, cols:${grid.cols}, size:${grid.cells.size}")
    }

    @Test
    fun `assign the correct coordinate per index`() {
        val grid = Grid<Int>(4, 4)

        assertEquals(4, grid.cells.indexOf(grid[0, 1]))
        assertEquals(9, grid.cells.indexOf(grid[1, 2]))
        assertEquals(12, grid.cells.indexOf(grid[0, 3]))
    }

    @Test
    fun `retrieve the correct neighbors for cells`() {
        val grid = Grid<Int>(4, 4)

        // assign the respective index as data
        grid.cells.forEach { it.data = it.y * 4 + it.x }

        val neighborData = grid[0, 2].neighbors
                .map { it.value.data }
                .toSet()

        assertEquals(setOf(4, 9, 12), neighborData)

        println("neighbor indices: $neighborData")
    }
}

internal class Cells {
    @Test
    fun `have to right number of neighbors in a given direction`() {
        val grid = Grid<Int>(4, 4)
        val cell = grid[3, 2]
        val leftNeighbors = cell.numberOfNeighborsInDirection(Vector2.LEFT)

        assertEquals(3, leftNeighbors)

        println("cell:(${cell.x},${cell.y}) has $leftNeighbors neighbors to the left")
    }
}