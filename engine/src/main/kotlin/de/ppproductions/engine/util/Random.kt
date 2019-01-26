package de.ppproductions.engine.util

import java.util.Random
import kotlin.math.abs

// TODO(Some time later, set rng object and seed once a new game is started)
object Random {
    private val rng = Random()

    val what = (1..5).random()

    fun range(from: Int = 0, to: Int) : Int {
        return rng.nextInt(abs(from - to) + 1) + from
    }

    fun range(from: Float = 0f, to: Float) : Float {
        return rng.nextFloat() * abs(from - to) + from
    }

    fun range(from: Double = 0.0, to: Double) : Double {
        return rng.nextDouble() * abs(from - to) + from
    }

    val bool: Boolean = rng.nextBoolean()

    fun <T> element(list: List<T>): T {
        val index = rng.nextInt(list.size)
        list.random()
        return list[index]
    }
}