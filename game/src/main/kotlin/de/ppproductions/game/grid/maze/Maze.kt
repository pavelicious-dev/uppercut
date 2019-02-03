package de.ppproductions.game.grid.maze

import de.ppproductions.game.grid.Coordinate
import de.ppproductions.game.grid.Direction
import de.ppproductions.game.grid.Grid
import de.ppproductions.game.grid.Grid.Cell
import de.ppproductions.game.grid.Vector2Int
import java.util.*

class Maze(val width: Int, val height: Int) {
    val grid: Grid<Tile> = Grid(width, height) { Tile() }

    lateinit var startCell: Cell<Tile>
    private lateinit var currentCell: Cell<Tile>
    private val stack: Stack<Cell<Tile>> = Stack()

    val areals: MutableList<Areal> = mutableListOf()
    val deadEnds: List<Cell<Tile>> by lazy {
        grid.cells.filter { cell ->
            cell.data.walls.filter { it }.size == 3
        }
    }


    fun generateAreals(areals: Int, numberOfTries: Int = 1000) {
        for (i in 0 until areals) {
            val size = Areal.sizes.random()

            tries@ for (j in 0 until numberOfTries) {
                val unvisitedCells = grid.cells.filter {
                    it.coordinate.x != 0 && it.coordinate.y != 0 &&
                            !it.data.isVisited && !it.data.flanksAreal
                }
                val randomCell = unvisitedCells.random().coordinate

                val rightNeighbors = grid.cellsUntilEdge(randomCell, Direction.right)
                if (rightNeighbors < size.x)
                    continue@tries

                val downNeighbors = grid.cellsUntilEdge(randomCell, Direction.down)
                if (downNeighbors < size.y)
                    continue@tries

                if (isValidArealSpot(randomCell, size)) {
                    createAreal(randomCell, size)
                    break@tries
                }
            }
        }
    }


    private fun isValidArealSpot(position: Coordinate, size: Vector2Int): Boolean {
        for (y in 0 until size.y) {
            for (x in 0 until size.x) {
                val cell = grid[position + Coordinate(x, y)]
                if (cell.data.belongsToAreal || cell.data.flanksAreal)
                    return false
            }
        }
        return true
    }


    private fun createAreal(position: Coordinate, size: Vector2Int) {
        for (y in 0 until size.y) {
            for (x in 0 until size.x) {
                val cell = grid[position + Coordinate(x, y)]
                with(cell.data) {
                    topWall = false
                    rightWall = false
                    bottomWall = false
                    leftWall = false

                    belongsToAreal = true
                }

                var neighbor: Cell<Tile>
                when {
                    x == 0 && cell.left -> {
                        neighbor = grid[cell.coordinate + Direction.left]
                        neighbor.data.flanksAreal = true
                        if (neighbor.data.rightWall) cell.data.leftWall = true
                    }
                    x == size.x - 1 && cell.right -> {
                        neighbor = grid[cell.coordinate + Direction.right]
                        neighbor.data.flanksAreal = true
                        if (neighbor.data.leftWall) cell.data.rightWall = true
                    }
                }
                when {
                    y == 0 && cell.up -> {
                        neighbor = grid[cell.coordinate + Direction.up]
                        neighbor.data.flanksAreal = true
                        if (neighbor.data.bottomWall) cell.data.topWall = true
                    }
                    y == size.y - 1 && cell.down -> {
                        neighbor = grid[cell.coordinate + Direction.down]
                        neighbor.data.flanksAreal = true
                        if (neighbor.data.topWall) cell.data.bottomWall = true
                    }
                }

                if (x != 0 && y != 0 && x != size.x - 1 && y != size.y - 1)
                    cell.data.isVisited = true
            }
        }
        areals.add(Areal(position, size))
    }


    fun generateAisles() {
        startCell = grid.cells.random()
        currentCell = startCell

        do {
            currentCell.data.isVisited = true
            val unvisitedNeighbors = grid.getNeighbors(currentCell)
                    .filter { !it.value.data.isVisited }

            if (unvisitedNeighbors.isEmpty()) {
                currentCell = stack.pop()
            } else {
                stack.push(currentCell)

                val randomNeighbor = unvisitedNeighbors.entries.random()
                val neighborCell = randomNeighbor.value
                neighborCell.data.isVisited = true

                removeWallsBetween(currentCell, randomNeighbor)

                currentCell = neighborCell
            }
        } while (currentCell != startCell)
    }


    private fun removeWallsBetween(cell: Cell<Tile>, neighbor: Map.Entry<Direction, Cell<Tile>>) {
        val tile = cell.data
        val other = neighbor.value.data
        when (neighbor.key) {
            Direction.up -> {
                tile.topWall = false
                other.bottomWall = false
            }
            Direction.down -> {
                tile.bottomWall = false
                other.topWall = false
            }
            Direction.right -> {
                tile.rightWall = false
                other.leftWall = false
            }
            Direction.left -> {
                tile.leftWall = false
                other.rightWall = false
            }
        }
    }
}