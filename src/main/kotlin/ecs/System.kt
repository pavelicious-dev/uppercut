package ecs

import kotlinx.coroutines.experimental.launch
import tornadofx.*
import java.util.*
import kotlin.concurrent.fixedRateTimer

interface System

interface InitializeSystem : System {
    fun initialize()
}

interface ExecuteSystem : System {
    fun execute(deltaTime: Double)
}

interface CleanupSystem : System {
    fun cleanup()
}

interface ReactiveSystem {
    val entities: List<Entity>
}

interface EventSystem<A : Event.Arguments> : InitializeSystem {
    val event: Event<A>
    val filter: EventFilter<A>

    override fun initialize() {
        event +=  EventListener(filter = filter){ arguments ->  handle(arguments) }
    }
    
    fun handle(args: A)
}

interface IterateSystem : ReactiveSystem, ExecuteSystem {
    override fun execute(deltaTime: Double) {
        for (entity in entities)
            launch { processEntity(entity, deltaTime) }
    }

    fun processEntity(entity: Entity, deltaTime: Double)
}

abstract class TimedSystem(val period: Long, val delay: Long = 0L) : InitializeSystem {
    lateinit var timer: Timer

    override fun initialize() {
        timer = fixedRateTimer(period = period, initialDelay = delay) {
            tick()
        }
    }

    abstract fun tick()
}


object Systems {
    private val initializeSystems: MutableSet<InitializeSystem> = mutableSetOf()
    private val executeSystems: MutableSet<ExecuteSystem> = mutableSetOf()
    private val cleanupSystems: MutableSet<CleanupSystem> = mutableSetOf()

    var stop: Boolean = false

    operator fun plusAssign(system: System) {
        if (system is InitializeSystem)
            initializeSystems.add(system)

        if (system is ExecuteSystem)
            executeSystems.add(system)

        if (system is CleanupSystem)
            cleanupSystems.add(system)
    }

    fun initialize() {
        for (system in initializeSystems)
            launch { system.initialize() }
    }

    operator fun minusAssign(system: System) {
        if (system is ExecuteSystem)
            executeSystems.remove(system)

        if (system is CleanupSystem)
            cleanupSystems.remove(system)
    }

    fun update(deltaTime: Double) {
        if (stop)
            return

        for (system in executeSystems)
            launch { system.execute(deltaTime) }

        for (system in cleanupSystems)
            launch { system.cleanup() }

        Pool.cleanup()
    }
}