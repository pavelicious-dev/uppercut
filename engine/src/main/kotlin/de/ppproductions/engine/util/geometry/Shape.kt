package de.ppproductions.engine.util.geometry

abstract class Shape(var position: Vector2 = Vector2.zero) {
    abstract val bounds: Rectangle

    val min: Vector2 by lazy { bounds.position }
    val max: Vector2 by lazy { bounds.position + bounds.size }


    operator fun contains(point: Vector2) = isPointInside(point)

    abstract fun isPointInside(point: Vector2): Boolean
    abstract fun intersects(other: Shape): Boolean
}





