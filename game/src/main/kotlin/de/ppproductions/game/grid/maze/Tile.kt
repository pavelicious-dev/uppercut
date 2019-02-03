package de.ppproductions.game.grid.maze

import de.ppproductions.game.grid.Direction

class Tile {
    val walls: BooleanArray = BooleanArray(4) { true }

    var topWall: Boolean
        get() = walls[0]
        set(value) { walls[0] = value }
    var rightWall: Boolean
        get() = walls[1]
        set(value) { walls[1] = value }
    var bottomWall: Boolean
        get() = walls[2]
        set(value) { walls[2] = value }
    var leftWall: Boolean
        get() = walls[3]
        set(value) { walls[3] = value }

    var isVisited: Boolean = false
    var belongsToAreal: Boolean = false
    var flanksAreal: Boolean = false


    companion object {
        val archeTypes: Map<Set<Direction>, Walls> = mapOf(
                emptySet<Direction>() to Walls.NO_WALLS,

                setOf(Direction.up) to Walls.TOP,
                setOf(Direction.right) to Walls.RIGHT,
                setOf(Direction.down) to Walls.BOTTOM,
                setOf(Direction.left) to Walls.LEFT,

                setOf(Direction.up, Direction.right) to Walls.TOP_RIGHT,
                setOf(Direction.right, Direction.down) to Walls.RIGHT_BOTTOM,
                setOf(Direction.down, Direction.left) to Walls.BOTTOM_LEFT,
                setOf(Direction.left, Direction.up) to Walls.LEFT_TOP,
                setOf(Direction.up, Direction.down) to Walls.TOP_BOTTOM,
                setOf(Direction.left, Direction.right) to Walls.LEFT_RIGHT,

                setOf(Direction.up, Direction.right, Direction.down) to Walls.TOP_RIGHT_BOTTOM,
                setOf(Direction.right, Direction.down, Direction.left) to Walls.RIGHT_BOTTOM_LEFT,
                setOf(Direction.down, Direction.left, Direction.up) to Walls.BOTTOM_LEFT_UP,
                setOf(Direction.left, Direction.up, Direction.right) to Walls.LEFT_TOP_RIGHT
        )
    }
}