package de.ppproductions.game.world.maze

import de.ppproductions.engine.util.Vector2

class Tile {
    val walls: MutableMap<Vector2, Boolean> = mutableMapOf(
            Vector2.UP to true,
            Vector2.RIGHT to true,
            Vector2.DOWN to true,
            Vector2.LEFT to true
    )

    var isVisited: Boolean = false
    var belongsToAreal: Boolean = false
    var flanksAreal: Boolean = false

    var topWall: Boolean
        get() = walls.getValue(Vector2.UP)
        set(value) = walls.set(Vector2.UP, value)

    var rightWall: Boolean
        get() = walls.getValue(Vector2.RIGHT)
        set(value) = walls.set(Vector2.RIGHT, value)

    var bottomWall: Boolean
        get() = walls.getValue(Vector2.DOWN)
        set(value) = walls.set(Vector2.DOWN, value)

    var leftWall: Boolean
        get() = walls.getValue(Vector2.LEFT)
        set(value) = walls.set(Vector2.LEFT, value)


    companion object {
        val ARCHETYPES: Map<Set<Vector2>, Walls> = mapOf(
                emptySet<Vector2>() to Walls.NO_WALLS,

                setOf(Vector2.UP) to Walls.TOP,
                setOf(Vector2.RIGHT) to Walls.RIGHT,
                setOf(Vector2.DOWN) to Walls.BOTTOM,
                setOf(Vector2.LEFT) to Walls.LEFT,

                setOf(Vector2.UP, Vector2.RIGHT) to Walls.TOP_RIGHT,
                setOf(Vector2.RIGHT, Vector2.DOWN) to Walls.RIGHT_BOTTOM,
                setOf(Vector2.DOWN, Vector2.LEFT) to Walls.BOTTOM_LEFT,
                setOf(Vector2.LEFT, Vector2.UP) to Walls.LEFT_TOP,
                setOf(Vector2.UP, Vector2.DOWN) to Walls.TOP_BOTTOM,
                setOf(Vector2.LEFT, Vector2.RIGHT) to Walls.LEFT_RIGHT,

                setOf(Vector2.UP, Vector2.RIGHT, Vector2.DOWN) to Walls.TOP_RIGHT_BOTTOM,
                setOf(Vector2.RIGHT, Vector2.DOWN, Vector2.LEFT) to Walls.RIGHT_BOTTOM_LEFT,
                setOf(Vector2.DOWN, Vector2.LEFT, Vector2.UP) to Walls.BOTTOM_LEFT_UP,
                setOf(Vector2.LEFT, Vector2.UP, Vector2.RIGHT) to Walls.LEFT_TOP_RIGHT
        )
    }
}