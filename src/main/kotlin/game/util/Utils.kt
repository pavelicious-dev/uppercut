package game.util

import game.components.Position
import kotlin.math.atan2

object Utils {

    fun angleBetween(from: Position, to: Position): Double {
        val distance = Position(to.x - from.x, to.y - from.y)
        val radians = atan2(distance.y, distance.x)
        var degrees = Math.toDegrees(radians) + 90.0
        if (degrees < 0.0)
            degrees = 360.0 - (-degrees)

        return degrees
    }
}