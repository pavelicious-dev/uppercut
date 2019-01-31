package de.ppproductions.ecs

import java.util.*
import kotlin.reflect.KClass
import kotlin.reflect.full.createInstance

class Entity(val world: World) {
    var id: Int = -1
    var name: String = ""
    val components: IntArray by lazy { IntArray(world.numberOfComponents) }
    val componentBits: BitSet by lazy { BitSet(world.numberOfComponents) }


    infix fun add(component: Component) = world.addComponent(this, component)


    operator fun Component.unaryPlus() = add(this)


    inline fun <reified T : Component> add(init: T.() -> Unit) {
        val component = T::class.createInstance()
        component.apply(init)
        add(component)
    }

    inline fun <reified T : Component> has(): Boolean =
            componentBits[world.indexOf(T::class)]


    inline fun <reified T : Component> get(): T = world.getComponentOfType(this)


    inline fun <reified T : Component> remove() =
            world.removeComponentOfType<T>(this)


    fun destroy() = world.removeEntity(id)


    override fun toString(): String = if (name.isBlank()) "Entity_$id" else name
}


data class EntityAdded(val entity: Entity) : Event.Arguments

data class EntityRemoved(val entity: Entity) : Event.Arguments
