package game.util

import java.util.Random
import kotlin.math.abs

object Random {
    private val rng = Random()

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
        return list[index]
    }
}