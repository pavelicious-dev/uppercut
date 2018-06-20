package ecs.systems

import ecs.System

abstract class ExecuteSystem : System {
    var isRunning: Boolean = true
    abstract fun execute(deltaTime: Double)
}