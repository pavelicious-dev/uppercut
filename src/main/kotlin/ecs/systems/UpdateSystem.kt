package ecs.systems

import ecs.System


sealed class UpdateSystem : System {
    var isRunning: Boolean = true
}

abstract class ExecuteSystem : UpdateSystem() {
    abstract fun execute(deltaTime: Double)
}

abstract class RenderSystem : UpdateSystem() {
    abstract fun render()
}