package de.ppproductions.game.world.maze

import de.ppproductions.engine.util.Random
import de.ppproductions.engine.util.Vector2
import de.ppproductions.game.world.Cell
import de.ppproductions.game.world.Grid
import java.util.*

class Maze(val width: Int, val height: Int) {
    val grid: Grid<Tile> = Grid(width, height)
    lateinit var startCell: Cell<Tile>

    private val stack: Stack<Cell<Tile>> = Stack()
    private lateinit var currentCell: Cell<Tile>

    val areals: MutableList<Areal> = mutableListOf()

    val deadEnds: List<Cell<Tile>> by lazy {
        grid.cells.filter { it.data.walls.filter { it.value }.size == 3 }
    }

    init {
        for (cell in grid.cells)
            cell.data = Tile()
    }

    fun generateAreals(areals: Int, numberOfTries: Int = 1000) {
        for (i in 0 until areals) {
            val size = Random.element(Areal.SIZES)

            tries@ for (j in 0 until numberOfTries) {
                val unvisitedCells = grid.cells.filter { !it.data.isVisited && !it.data.flanksAreal }
                val randomCell = Random.element(unvisitedCells)

                val rightNeighbors = randomCell.numberOfNeighborsInDirection(Vector2.RIGHT)
                if (rightNeighbors <= size.x)
                    continue@tries

                val downNeighbors = randomCell.numberOfNeighborsInDirection(Vector2.DOWN)
                if (downNeighbors <= size.y)
                    continue@tries

                if (isValidAreal(Vector2(randomCell.x, randomCell.y), size)) {
                    createAreal(Vector2(randomCell.x, randomCell.y), size)
                    break@tries
                }
            }
        }
    }

    private fun createAreal(position: Vector2, size: Vector2) {
        for (y in 0 until size.y) {
            for (x in 0 until size.x) {
                val cell = grid[position.x + x, position.y + y]
                cell.data.walls.entries.forEach { it.setValue(false) }
                cell.data.belongsToAreal = true

                if (x == 0) {
                    val leftTile = cell.leftNeighbor?.data
                    leftTile?.flanksAreal = true
                    leftTile?.rightWall?.let { cell.data.leftWall = true }
                } else if (x == size.x - 1) {
                    val rightTile = cell.rightNeighbor?.data
                    rightTile?.flanksAreal = true
                    rightTile?.leftWall?.let { cell.data.rightWall = true }
                }

                if (y == 0) {
                    val topTile = cell.topNeighbor?.data
                    topTile?.flanksAreal = true
                    topTile?.bottomWall?.let { cell.data.topWall = true }
                } else if (y == size.y - 1) {
                    val bottomTile = cell.bottomNeighbor?.data
                    bottomTile?.flanksAreal = true
                    bottomTile?.topWall?.let { cell.data.bottomWall = true }
                }

                if (x != 0 && y != 0 && x != size.x - 1 && y != size.y - 1)
                    cell.data.isVisited = true
            }
        }
        areals.add(Areal(position, size))
    }

    private fun isValidAreal(position: Vector2, size: Vector2): Boolean {
        for (y in 0 until size.y) {
            for (x in 0 until size.x) {
                val cell = grid[position.x + x, position.y + y]
                if (cell.x == 0 || cell.x == grid.cols - 1)
                    return false
                if (cell.y == 0 || cell.y == grid.rows - 1)
                    return false
                if (cell.data.belongsToAreal || cell.data.flanksAreal)
                    return false
            }
        }
        return true
    }

    fun generateAisles() {
        startCell = Random.element(grid.cells.asList())
        currentCell = startCell

        do {
            currentCell.data.isVisited = true
            val unvisitedNeighbors = currentCell.neighbors.filter { !it.value.data.isVisited }
            if (unvisitedNeighbors.isNotEmpty()) {
                stack.push(currentCell)

                val randomNeighbor = Random.element(unvisitedNeighbors.values.toList())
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
        when (cell.directionTo(neighbor)) {
            Vector2.UP -> {
                tile.topWall = false; other.bottomWall = false
            }
            Vector2.RIGHT -> {
                tile.rightWall = false; other.leftWall = false
            }
            Vector2.DOWN -> {
                tile.bottomWall = false; other.topWall = false
            }
            Vector2.LEFT -> {
                tile.leftWall = false; other.rightWall = false
            }
        }
    }
}