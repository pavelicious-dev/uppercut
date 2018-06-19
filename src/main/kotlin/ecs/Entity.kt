package ecs

import generated.*
import java.util.*
import kotlin.reflect.KClass
import kotlin.reflect.full.createInstance

class Entity internal constructor(private val index: Int) {
    var name: String = ""
    val components: Array<Component?> = arrayOfNulls(MAX_COMPONENTS)
    val componentBits: BitSet = BitSet(MAX_COMPONENTS)
    val families: MutableSet<BitSet> = mutableSetOf()


    /**
     * Adds a single [Component]
     */
    fun add(component: Component) {
        addComponent(component)
        Component.onComponentAdded.dispatch(ComponentAdded(this, component))
    }


    /**
     * Adds an instance of [Component]-type [T] after applying the [init] function
     */
    inline fun <reified T : Component> add(init: T.() -> Unit) {
        val component = T::class.createInstance()
        component.apply(init)
        add(component)
    }


    /**
     * Operates on the actual [components] array and sets the according [componentBits]
     */
    private fun addComponent(component: Component) {
        val index = component::class.index
        components[index] = component
        componentBits[index] = true
    }


    /**
     * Convenience function for adding multiple [components] at once
     * without triggering the [Component.onComponentAdded] event each time
     */
    fun add(components: List<Component>) {
        for (component in components)
            addComponent(component)

        Component.onComponentsAdded.dispatch(ComponentsAdded(this, components))
    }


    /**
     * Tells whether this [Entity] has a [Component] of the given type
     */
    inline fun <reified T : Component> hasComponent(): Boolean {
        return components[T::class.index] != null
    }


    /**
     * Retrieves the [Component] of the given type. Be aware of NPEs.
     */
    inline fun <reified T : Component> get(): T {
        return components[T::class.index] as T
    }


    inline fun <reified T : Component> remove() {
        val index = T::class.index
        val component = components[index]
        component?.let {
            components[index] = null
            componentBits[index] = false
            Component.onComponentRemoved.dispatch(ComponentRemoved(this, it))
        }
    }


    /**
     * Adds a single [Component]. Usage: [Entity] += [Component]
     */
    operator fun plusAssign(component: Component) = add(component)


    @Suppress("UNUSED_PARAMETER")
    inline operator fun <reified T : Component> minusAssign(componentClass: KClass<T>) {
        remove<T>()
    }


    override fun toString(): String {
        return if (name.isBlank()) "Entity_$index" else name
    }


    fun printComponents(): String {
        return components.asSequence()
                .filterNotNull()
                .map { it::class.simpleName }
                .toList().toString()
    }


    companion object {
        val onEntityAdded: Event<EntityAdded> = Event()
        val onEntityRemoved: Event<EntityRemoved> = Event()
    }
}


data class EntityAdded(val entity: Entity) : Event.Arguments

data class EntityRemoved(val entity: Entity) : Event.Arguments
