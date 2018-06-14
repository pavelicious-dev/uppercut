package game.util

import game.components.Position
import javafx.geometry.Point2D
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

    fun normalizedDirection(from: Position, to: Position): Point2D {
        val direction = Point2D(to.x - from.x, to.y - from.y)
        return direction.normalize()
    }
}