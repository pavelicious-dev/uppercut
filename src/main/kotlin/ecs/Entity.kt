package ecs

import generated.*
import tornadofx.*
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
        val old = addComponent(component)
        when (old) {
            null -> Component.onComponentAdded.dispatch(ComponentAdded(this, component))
            else -> Component.onComponentReplaced.dispatch(ComponentReplaced(this, old, component))
        }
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
     * Operates on the actual [components] array and sets the according [componentBits].
     * Returns the old component when replaced
     */
    private fun addComponent(component: Component): Component? {
        val index = component::class.index
        val existing = components[index]

        components[index] = component
        componentBits[index] = true
        component.owner = this

        addRequiredComponents(component)
        return existing
    }


    /**
     * Evaluates the dependencies for the given [component] and adds those components as well
     */
    private fun addRequiredComponents(component: Component) {
        component::class.annotations
                .filter { it is Requires }
                .forEach {
                    val required = (it as Requires).component
                    if (!hasComponent(required))
                        add(required.createInstance())
                }
    }


    /**
     * Convenience function for adding multiple [components] at once
     * without triggering the [Component.onComponentAdded] event each time
     */
    fun add(components: List<Component>) {
        val oldAndNew = components
                .map { Pair(addComponent(it), it) }
                .partition { it.first == null }

        val added = oldAndNew.first.map { it.second }
        if (added.isNotEmpty())
            Component.onComponentsAdded.dispatch(ComponentsAdded(this, added))

        val replaced = oldAndNew.second.toMap()
        if (replaced.isNotEmpty())
            Component.onComponentsReplaced.dispatch(
                    ComponentsReplaced(this,
                            replaced.keys.filterNotNull(),
                            replaced.values.toList()))
    }


    /**
     * Convenience function for [hasComponent]
     */
    inline fun <reified T : Component> has(): Boolean {
        return hasComponent(T::class)
    }


    /**
     * Tells whether this [Entity] has a [Component] of the given type
     */
    fun hasComponent(type: KClass<out Component>): Boolean {
        return components[type.index] != null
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
        val componentString = components.asSequence()
                .filterNotNull()
                .joinToString(separator = ",\n\t") { it.toString() }

        return "$this: {\n\t$componentString\n}"
    }


    companion object {
        val onEntityAdded: Event<EntityAdded> = Event()
        val onEntityRemoved: Event<EntityRemoved> = Event()
    }
}


data class EntityAdded(val entity: Entity) : Event.Arguments

data class EntityRemoved(val entity: Entity) : Event.Arguments
