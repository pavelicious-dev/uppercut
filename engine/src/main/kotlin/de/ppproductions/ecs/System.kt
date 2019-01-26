package de.ppproductions.ecs

import javafx.scene.layout.Region
import tornadofx.*
import kotlin.properties.Delegates


abstract class System(val world: World) {
    open var isActive: Boolean = true
}


interface Initializer {
    fun initialize()
}


abstract class Executer(world: World) : System(world) {
    abstract fun execute(deltaTime: Double)
}


abstract class Renderer(world: World) : System(world) {
    abstract fun render()
}


interface EventObserver<A : Event.Arguments> : Initializer {
    val event: Event<A>
    val filter: EventFilter<A>

    override fun initialize() {
        event += EventListener(filter) { handle(it) }
    }

    fun handle(args: A)
}


interface ComponentObserver : EventObserver<FamilyChanged> {
    val world: World
    val family: ComponentFamily
    var components: List<ComponentGroup>

    override val event: Event<FamilyChanged>
        get() = world.events[FamilyChanged::class]

    override val filter: EventFilter<FamilyChanged>
        get() = { it.family == family.bits }

    override fun initialize() {
        components = world.componentsFor(family)
        super.initialize()
    }

    override fun handle(args: FamilyChanged) {
        components = world.componentsFor(family)
    }
}


abstract class ComponentProcessor(world: World) : Executer(world), ComponentObserver {
    override var components: List<ComponentGroup> = emptyList()

    override fun execute(deltaTime: Double) {
        for (group in components.iterator())
            processComponents(group, deltaTime)
    }

    abstract fun processComponents(group: ComponentGroup, deltaTime: Double)
}


abstract class ComponentRenderer(world: World, val region: Region) : Renderer(world), ComponentObserver {
    override var components: List<ComponentGroup> = emptyList()

    override var isActive: Boolean by Delegates.observable(true) { _, _, newValue ->
        if (newValue) region.show() else region.hide()
    }
}


abstract class TimedSystem(world: World) : Initializer, Executer(world) {
    abstract val period: Double
    protected var timeUntilTick: Double = 0.0

    override fun initialize() {
        timeUntilTick = period
    }

    override fun execute(deltaTime: Double) {
        timeUntilTick -= deltaTime
        if (timeUntilTick <= 0.0) {
            timeUntilTick = period
            tick()
        }
    }

    abstract fun tick()
}


data class SystemAdded(val system: System) : Event.Arguments
data class SystemRemoved(val system: System) : Event.Arguments