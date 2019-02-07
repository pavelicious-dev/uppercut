package de.ppproductions.engine.util.geometry

import kotlin.math.PI
import kotlin.math.abs
import kotlin.math.cos
import kotlin.math.sin

class Circle(position: Vector2, val radius: Double) : Shape(position) {
    val diameter: Double by lazy { radius * 2 }

    override val bounds: Rectangle
        get() = Rectangle(
                position = Vector2(position.x - radius, position.y - radius),
                size = Vector2(diameter, diameter)
        )


    override fun isPointInside(point: Vector2): Boolean =
            point..position < radius


    override fun intersects(other: Shape): Boolean {
        return when (other) {
            is Circle -> {
                val d = position distanceTo other.position
                d <= radius + other.radius && d >= abs(radius - other.radius)
            }
            is Rectangle -> position in other || bounds.intersects(other)
            else -> false
        }
    }


    fun toPolygon(edges: Int): Polygon {
        val angleStep = 2 * PI / edges
        var angle = 0.0
        val points = (0 until edges).map {
            val x = position.x + cos(angle) * radius
            val y = position.y + sin(angle) * radius
            angle += angleStep
            Vector2(x, y)
        }
        return Polygon(points.toVectorArray().also { it.orderClockwise() })
    }
}