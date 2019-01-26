package de.ppproductions.engine.util

data class Vector2(val x: Int, val y: Int) {
    operator fun plus(other: Vector2): Vector2 {
        return Vector2(x + other.x, y + other.y)
    }

    companion object {
        val UP: Vector2 = Vector2(0, -1)
        val RIGHT: Vector2 = Vector2(1, 0)
        val DOWN: Vector2 = Vector2(0, 1)
        val LEFT: Vector2 = Vector2(-1, 0)
    }
}