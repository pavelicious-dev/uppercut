package de.ppproductions.engine.util.geometry

class Rectangle(position: Vector2, val size: Vector2) : Shape(position) {
    override val bounds: Rectangle
        get() = this

    val center: Vector2 by lazy { (max - min) * 0.5 }


    operator fun contains(other: Shape): Boolean {
        return when (other) {
            is Rectangle -> other.position in this && (other.position + other.size) in this
            is Circle -> other.bounds in this
            else -> false
        }
    }


    override fun isPointInside(point: Vector2): Boolean =
            point.x > min.x && point.x < max.x && point.y > min.y && point.y < max.y


    override fun intersects(other: Shape): Boolean {
        return when (other) {
            is Rectangle -> min.x <= other.max.x && other.min.x <= max.x &&
                    min.y <= other.max.y && other.min.y <= max.y

            is Circle -> other.position in this || other.bounds.intersects(this)
            else -> false
        }
    }


    fun toPolygon(): Polygon = Polygon(listOf(
            min, Vector2(min.x, max.y),
            max, Vector2(max.x, min.y)
    ).toVectorArray())
}