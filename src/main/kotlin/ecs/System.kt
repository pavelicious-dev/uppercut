package ecs

import ecs.systems.ExecuteSystem
import kotlinx.coroutines.experimental.launch

interface System

interface Initializer {
    fun initialize()
}

interface Cleaner {
    fun cleanup()
}

object Systems {
    private val executeSystems: MutableSet<ExecuteSystem> = mutableSetOf()
    private val cleanupSystems: MutableSet<Cleaner> = mutableSetOf()

    var stopAllSystems: Boolean = false

    operator fun plusAssign(system: System) {
        if (system is Initializer)
            system.initialize()

        if (system is ExecuteSystem)
            executeSystems.add(system)

        if (system is Cleaner)
            cleanupSystems.add(system)
    }

    operator fun minusAssign(system: System) {
        if (system is ExecuteSystem)
            executeSystems.remove(system)

        if (system is Cleaner)
            cleanupSystems.remove(system)
    }

    fun update(deltaTime: Double) {
        if (stopAllSystems)
            return

        for (system in executeSystems)
            if (system.isRunning)
                launch { system.execute(deltaTime) }

        for (system in cleanupSystems)
            launch { system.cleanup() }

        Pool.cleanup()
    }
}