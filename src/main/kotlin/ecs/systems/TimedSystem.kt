package ecs.systems

import ecs.Initializer

abstract class TimedSystem : ExecuteSystem(), Initializer {
    abstract val period: Long
    var timeUntilTick: Long = 0L

    override fun initialize() {
        timeUntilTick = period
    }

    override fun execute(deltaTime: Double) {
        timeUntilTick -= (deltaTime * 1000).toLong()
        if (timeUntilTick <= 0) {
            timeUntilTick = period
            tick()
        }
    }

    abstract fun tick()
}