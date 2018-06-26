package game.world

import game.util.Random
import game.util.Vector2
import java.util.*

class Maze(val width: Int, val height: Int) {
    val grid: Grid<Tile> = Grid(width, height)
    lateinit var startCell: Cell<Tile>

    private val stack: Stack<Cell<Tile>> = Stack()
    private lateinit var currentCell: Cell<Tile>

    val deadEnds: List<Cell<Tile>> by lazy {
        grid.cells.filter { it.data.walls.filter { it.value }.size == 3 }
    }

    init {
        for (cell in grid.cells)
            cell.data = Tile()
    }

    fun generate() {
        startCell = Random.element(grid.cells.asList())
        currentCell = startCell

        do {
            currentCell.data.isVisited = true
            val unvisitedNeighbors = currentCell.neighbors.filter { !it.data.isVisited }
            if (unvisitedNeighbors.isNotEmpty()) {
                stack.push(currentCell)

                val randomNeighbor = Random.element(unvisitedNeighbors)
                randomNeighbor.data.isVisited = true

                removeWallsBetween(currentCell, randomNeighbor)

                currentCell = randomNeighbor
            } else {
                currentCell = stack.pop()
            }
        } while (currentCell != startCell)
    }

    private fun removeWallsBetween(cell: Cell<Tile>, neighbor: Cell<Tile>) {
        val tile = cell.data
        val other = neighbor.data

        val neighborDirection = Vector2(neighbor.x - cell.x, neighbor.y - cell.y)
        when (neighborDirection) {
            Vector2.UP -> { tile.walls.set(Vector2.UP, false); other.walls.set(Vector2.DOWN, false) }
            Vector2.RIGHT -> { tile.walls.set(Vector2.RIGHT, false); other.walls.set(Vector2.LEFT, false) }
            Vector2.DOWN -> { tile.walls.set(Vector2.DOWN, false); other.walls.set(Vector2.UP, false) }
            Vector2.LEFT -> { tile.walls.set(Vector2.LEFT, false); other.walls.set(Vector2.RIGHT, false) }
        }
    }


    class Tile {
        val walls: MutableMap<Vector2, Boolean> = mutableMapOf(
                Vector2.UP to true,
                Vector2.RIGHT to true,
                Vector2.DOWN to true,
                Vector2.LEFT to true
        )

        var isVisited: Boolean = false

        // For future use (room archetypes)
        companion object {
            const val ALL_WALLS: String = "allWalls"
            const val LEFT_TOP_RIGHT: String = "leftTopRight"
            const val BOTTOM_LEFT_UP: String = "bottomLeftUp"
            const val RIGHT_BOTTOM_LEFT: String = "rightBottomLeft"
            const val TOP_RIGHT_BOTTOM: String = "topRightBottom"
            const val LEFT_RIGHT: String = "leftRight"
            const val TOP_BOTTOM: String = "topBottom"
            const val LEFT_TOP: String = "leftTop"
            const val TOP_RIGHT: String = "topRight"
            const val RIGHT_BOTTOM: String = "rightBottom"
            const val BOTTOM_LEFT: String = "bottomLeft"
            const val TOP: String = "top"
            const val RIGHT: String = "right"
            const val BOTTOM: String = "bottom"
            const val LEFT: String = "left"

            val ARCHETYPES: Map<Set<Vector2>, String> = mapOf(
                    setOf(Vector2.UP) to TOP,
                    setOf(Vector2.RIGHT) to RIGHT,
                    setOf(Vector2.DOWN) to BOTTOM,
                    setOf(Vector2.LEFT) to LEFT,
                    setOf(Vector2.UP, Vector2.DOWN) to TOP_BOTTOM,
                    setOf(Vector2.LEFT, Vector2.RIGHT) to LEFT_RIGHT,
                    setOf(Vector2.LEFT, Vector2.UP) to LEFT_TOP,
                    setOf(Vector2.UP, Vector2.RIGHT) to TOP_RIGHT,
                    setOf(Vector2.RIGHT, Vector2.DOWN) to RIGHT_BOTTOM,
                    setOf(Vector2.DOWN, Vector2.LEFT) to BOTTOM_LEFT,
                    setOf(Vector2.LEFT, Vector2.UP, Vector2.RIGHT) to LEFT_TOP_RIGHT,
                    setOf(Vector2.DOWN, Vector2.LEFT, Vector2.UP) to BOTTOM_LEFT_UP,
                    setOf(Vector2.RIGHT, Vector2.DOWN, Vector2.LEFT) to RIGHT_BOTTOM_LEFT,
                    setOf(Vector2.UP, Vector2.RIGHT, Vector2.DOWN) to TOP_RIGHT_BOTTOM,
                    setOf(Vector2.UP, Vector2.RIGHT, Vector2.DOWN, Vector2.LEFT) to ALL_WALLS
            )
        }
    }

}