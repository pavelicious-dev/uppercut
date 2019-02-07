package de.ppproductions.engine.util.geometry

import kotlin.math.abs

data class Polygon(val points: VectorArray) : Shape(points[0]) {
    val lines: List<Line>
        get() = points.vectors.mapIndexed { index, point ->
            Line(point, points[(index + 1) % points.size])
        }

    val original: VectorArray = points.copy()

    override val bounds: Rectangle
        get() {
            val x = points.xCoordinates
            val y = points.yCoordinates
            val min = Vector2(x.min()!!, y.min()!!)
            val max = Vector2(x.max()!!, y.max()!!)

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


//    infix fun and(other: Polygon): Polygon {
//        val intersection = mutableSetOf<Vector2>()
//        intersection.addAll(points.filter { it in other })
//        intersection.addAll(other.points.filter { it in this })
//        intersection.addAll(this x other)
//
//        return Polygon(intersection.orderClockwise())
//    }
//
//
//    infix fun or(other: Polygon): Polygon {
//        val intersection = mutableSetOf<Vector2>()
//        intersection.addAll(points.filter { it !in other })
//        intersection.addAll(other.points.filter { it !in this })
//        intersection.addAll(this x other)
//
//        return Polygon(intersection.orderClockwise())
//    }
//
//
//    infix fun not(other: Polygon): Polygon {
//        val intersection = mutableSetOf<Vector2>()
//        intersection.addAll(points.filter { it !in other })
//        intersection.addAll(other.points.filter { it in this })
//        intersection.addAll(this x other)
//
//        return Polygon(intersection.orderClockwise())
//    }


    fun transform(newPosition: Vector2, newScale: Double, newRotation: Double) {
        var changed: Boolean
        val copy = original.copy()
        with(copy) {
            val shouldScale = abs(scale - newScale) >= scaleThreshold
            if (shouldScale) scale(newScale)

            val shouldRotate = abs(rotation - newRotation) >= rotationThreshold
            if (shouldRotate) rotate(-newRotation)

            val translation = newPosition - center
            val shouldTranslate = abs(translation.x) >= translationThreshold &&
                    abs(translation.y) >= translationThreshold
            if (shouldTranslate) translate(translation)

            changed = shouldScale || shouldRotate || shouldTranslate
        }

        if (changed) for (i in 0 until copy.size) points[i] = copy[i]
    }
}