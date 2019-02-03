package de.ppproductions.game.grid

data class Vector2Int(val x: Int = 0, val y: Int = 0) {
    operator fun plus(other: Vector2Int) = Vector2Int(x + other.x, y + other.y)
    operator fun minus(other: Vector2Int) = Vector2Int(x - other.x, y - other.y)

    companion object {
        val up = Vector2Int(0, -1)
        val right = Vector2Int(1, 0)
        val down = Vector2Int(0, 1)
        val left = Vector2Int(-1, 0)
    }
}