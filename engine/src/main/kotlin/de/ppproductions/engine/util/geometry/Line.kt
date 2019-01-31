package de.ppproductions.engine.util.geometry

import de.ppproductions.engine.util.Settings.EPSILON

data class Line(val from: Vector2, val to: Vector2) {
    val vector: Vector2 by lazy { to - from }

    // Coordinate Form
    private val a: Double by lazy { from.y - to.y }
    private val b: Double by lazy { to.x - from.x }
    private val c: Double by lazy { to.x * from.y - from.x * to.y }


    operator fun contains(point: Vector2): Boolean {
        fun Double.within(p: Double, r: Double): Boolean =
            this in (p - EPSILON)..(r + EPSILON) ||
                    this in (r - EPSILON)..(p + EPSILON)

        return point.x.within(from.x, to.x) && point.y.within(from.y, to.y)
    }


    infix fun x(other: Line): Vector2? {
        val det = this.vector det other.vector
        if (det == 0.0)
            return null

        val sx = (c * other.b - other.c * b) / det
        val sy = (a * other.c - other.a * c) / det
        val s = Vector2(sx, sy)

        val inside = s in this && s in other
        return if (inside) s else null
    }


    infix fun x(other: Polygon): List<Vector2> = other.lines.mapNotNull { this x it }
}