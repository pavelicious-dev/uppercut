package de.ppproductions.engine.util.geometry

import kotlin.math.*
import kotlin.system.measureNanoTime
import kotlin.system.measureTimeMillis

data class Polygon(var points: List<Vector2>) : Shape(points[0]) {
    val lines: List<Line>
        get() = points.mapIndexed { index, point ->
            Line(point, points[(index + 1) % points.size])
        }


    val original: List<Vector2> = points
    val center: Vector2 by lazy { original.center() }


    override val bounds: Rectangle
        get() {
            val xCoords = points.map { it.x }
            val yCoords = points.map { it.y }
            val min = Vector2(xCoords.min()!!, yCoords.min()!!)
            val max = Vector2(xCoords.max()!!, yCoords.max()!!)

            return Rectangle(min, max - min)
        }

    var rotation: Double = 0.0
    var scale: Double = 1.0

    val rotationThreshold: Double = 1.0
    val translationThreshold: Double = 0.01
    val scaleThreshold: Double = 0.1


    override fun intersects(other: Shape): Boolean = when (other) {
        is Polygon -> bounds.intersects(other.bounds) && (this x other).isNotEmpty()
        else -> false
    }


    override fun isPointInside(point: Vector2): Boolean {
        val det = lines.map { (point - it.from) det it.vector }
        return det.all { it < 0.0 } || det.all { it > 0.0 }
    }


    infix fun x(other: Polygon): List<Vector2> = lines.flatMap { it x other }


    infix fun and(other: Polygon): Polygon {
        val intersection = mutableSetOf<Vector2>()
        intersection.addAll(points.filter { it in other })
        intersection.addAll(other.points.filter { it in this })
        intersection.addAll(this x other)

        return Polygon(intersection.orderClockwise())
    }


    infix fun or(other: Polygon): Polygon {
        val intersection = mutableSetOf<Vector2>()
        intersection.addAll(points.filter { it !in other })
        intersection.addAll(other.points.filter { it !in this })
        intersection.addAll(this x other)

        return Polygon(intersection.orderClockwise())
    }


    infix fun not(other: Polygon): Polygon {
        val intersection = mutableSetOf<Vector2>()
        intersection.addAll(points.filter { it !in other })
        intersection.addAll(other.points.filter { it in this })
        intersection.addAll(this x other)

        return Polygon(intersection.orderClockwise())
    }


    fun translate(translation: Vector2) {
        val direction = translation - points.center()
        if (abs(direction.x) <= translationThreshold || abs(direction.y) <= translationThreshold)
            return

        points = points.map { it + direction }
    }


    fun rotate(angle: Double) {
        if (abs(rotation - angle) <= rotationThreshold)
            return

        points = original.map { (it).rotate(-angle) }
        rotation = angle
    }


    fun scale(newScale: Double) {
        val amount = abs(scale - newScale)
        if (amount <= scaleThreshold)
            return

        points = points.map { it * (1.0 / scale) * newScale }
        scale = newScale
    }
}


fun Iterable<Vector2>.center(): Vector2 =
        Vector2(map { it.x }.average(), map { it.y }.average())


fun Iterable<Vector2>.orderClockwise(): List<Vector2> =
        sortedBy {
            val direction = it - center()
            atan2(direction.y, direction.x)
        }