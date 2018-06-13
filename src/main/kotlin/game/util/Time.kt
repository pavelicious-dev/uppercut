package game.util

object Time {
    var deltaTime: Double = 0.016
    val framesPerSecond: Double
        get() = 1.0 / deltaTime
}