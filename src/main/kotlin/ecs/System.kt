package ecs

import ecs.systems.ExecuteSystem
import ecs.systems.RenderSystem
import ecs.systems.UpdateSystem
import kotlinx.coroutines.experimental.launch

interface System

interface Initializer {
    fun initialize()
}

interface Cleaner {
    fun cleanup()
}

object Systems {
    val updateSystems: MutableSet<UpdateSystem> = mutableSetOf()
    private val cleanupSystems: MutableSet<Cleaner> = mutableSetOf()

    var stopExecuting: Boolean = false

    operator fun plusAssign(system: System) {
        if (system is Initializer)
            system.initialize()

        if (system is UpdateSystem)
            updateSystems.add(system)

        if (system is Cleaner)
            cleanupSystems.add(system)
    }

    operator fun minusAssign(system: System) {
        if (system is UpdateSystem)
            updateSystems.remove(system)

        if (system is Cleaner)
            cleanupSystems.remove(system)
    }

    fun update(deltaTime: Double) {
        if (stopExecuting)
            return

        updateSystems.asSequence()
                .filter { it.isRunning && it is ExecuteSystem }
                .forEach { (it as ExecuteSystem).execute(deltaTime) }

        for (system in cleanupSystems)
            launch { system.cleanup() }

        Pool.cleanup()
    }

    fun render() {
        updateSystems.asSequence()
                .filter { it.isRunning && it is RenderSystem }
                .forEach { (it as RenderSystem).render() }
    }
}