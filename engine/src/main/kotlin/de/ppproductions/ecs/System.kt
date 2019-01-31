package de.ppproductions.ecs

import javafx.application.Platform
import javafx.beans.property.ListProperty
import javafx.collections.FXCollections
import javafx.collections.ListChangeListener
import javafx.collections.ObservableList
import javafx.scene.Node
import javafx.scene.canvas.Canvas
import javafx.scene.canvas.GraphicsContext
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


interface ComponentObserver {
    val components: ObservableList<ComponentGroup>
}

interface FamilyObserver : Initializer, ComponentObserver {
    val world: World
    val family: ComponentFamily

    override val components: ObservableList<ComponentGroup>
        get() = world.componentsFor(family).observable()


    override fun initialize() {
        world.events[AddedToFamily::class] += EventListener({ it.family == family.bits }) {
            components += world.group(it.entityId, family)
        }
        world.events[RemovedFromFamily::class] += EventListener({ it.family == family.bits }) {
            components -= world.group(it.entityId, family)
        }
    }
}


abstract class ComponentProcessor(world: World) : Executer(world), FamilyObserver {
    override fun execute(deltaTime: Double) {
        for (group in components)
            processComponents(group, deltaTime)
    }

    abstract fun processComponents(group: ComponentGroup, deltaTime: Double)
}


abstract class ComponentRenderer(world: World, val canvas: Canvas) : Renderer(world), FamilyObserver {
    val graphics: GraphicsContext = canvas.graphicsContext2D

    override var isActive: Boolean by Delegates.observable(true) { _, _, newValue ->
        if (newValue) canvas.show() else canvas.hide()
    }

    override fun render() {
        graphics.clearRect(0.0, 0.0, canvas.width, canvas.height)
        for (group in components)
            renderComponents(group)
    }

    abstract fun renderComponents(group: ComponentGroup)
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