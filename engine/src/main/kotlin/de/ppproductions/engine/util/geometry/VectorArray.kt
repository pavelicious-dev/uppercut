package de.ppproductions.engine.util.geometry

import kotlin.math.atan2
import kotlin.math.cos
import kotlin.math.sin

class VectorArray(val size: Int) {
    val xCoordinates: DoubleArray = DoubleArray(size)
    val yCoordinates: DoubleArray = DoubleArray(size)

    val center: Vector2
        get() = Vector2(xCoordinates.average(), yCoordinates.average())

    val vectors: List<Vector2>
        get() = (0 until size).map { this[it] }


    fun scale(value: Double) {
        for (i in 0 until size) {
            xCoordinates[i] *= value
            yCoordinates[i] *= value
        }
    }


    fun rotate(value: Double) {
        val angle = Math.toRadians(value)
        val cosinus = cos(angle)
        val sinus = sin(angle)

        for (i in 0 until size) {
            val x = xCoordinates[i]
            val y = yCoordinates[i]

            xCoordinates[i] = cosinus * x - sinus * y
            yCoordinates[i] = sinus * x + cosinus * y
        }
    }


    fun translate(value: Vector2) {
        for (i in 0 until size) {
            xCoordinates[i] += value.x
            yCoordinates[i] += value.y
        }
    }


    fun orderClockwise() {
        val centerPoint = center
        val ordered = vectors.sortedBy {
            val direction = it - centerPoint
            atan2(direction.y, direction.x)
        }

        for (i in 0 until size) {
            xCoordinates[i] = ordered[i].x
            yCoordinates[i] = ordered[i].y
        }
    }

    operator fun get(index: Int) = Vector2(xCoordinates[index], yCoordinates[index])

    operator fun set(index: Int, point: Vector2) {
        xCoordinates[index] = point.x
        yCoordinates[index] = point.y
    }


    fun copy(): VectorArray {
        return VectorArray(size).also {
            for (i in 0 until size) {
                it.xCoordinates[i] = xCoordinates[i]
                it.yCoordinates[i] = yCoordinates[i]
            }
        }
    }
}


fun List<Vector2>.toVectorArray(): VectorArray = VectorArray(size).also {
    for (i in 0 until size) it[i] = this[i]
}