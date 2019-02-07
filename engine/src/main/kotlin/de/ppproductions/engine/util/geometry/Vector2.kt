package de.ppproductions.engine.util.geometry

import kotlin.math.sqrt

data class Vector2(val x: Double = 0.0, val y: Double = 0.0) {
    val length: Double by lazy { sqrt(x * x + y * y) }
    val normalized: Vector2 by lazy { Vector2(x / length, y / length) }


    infix fun distanceTo(other: Vector2): Double = (this - other).length
    operator fun rangeTo(other: Vector2) = distanceTo(other)

    infix fun det(other: Vector2): Double = x * other.y - other.x * y

    operator fun plus(other: Vector2) = Vector2(x + other.x, y + other.y)
    operator fun minus(other: Vector2) = Vector2(x - other.x, y - other.y)
    operator fun times(scalar: Double) = Vector2(x * scalar, y * scalar)

    operator fun unaryMinus(): Vector2 = Vector2(-x, -y)


    companion object {
        val zero = Vector2(0.0, 0.0)
        val one = Vector2(1.0, 1.0)
    }
}