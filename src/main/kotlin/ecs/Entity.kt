package ecs

import generated.*
import java.util.*
import kotlin.reflect.KClass
import kotlin.reflect.full.createInstance

sealed class EntityArguments : Event.Arguments

data class EntityAdded(val entity: Entity) : EntityArguments()
data class EntityRemoved(val entity: Entity) : EntityArguments()

class Entity internal constructor(private val index: Int) {
    var name: String = ""
    val components: Array<Component?> = arrayOfNulls(MAX_COMPONENTS)
    val componentBits: BitSet = BitSet(MAX_COMPONENTS)

    val onComponentAdded: Event<ComponentAdded> = Event()
    val onComponentRemoved: Event<ComponentRemoved> = Event()


    fun add(component: Component) {
        val index = component::class.index
        components[index] = component
        componentBits[index] = true
        onComponentAdded.dispatch(this, ComponentAdded(component))
    }

    inline fun <reified T : Component> add(init: T.() -> Unit) {
        val component = T::class.createInstance()
        component.apply(init)
        add(component)
    }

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
            onComponentRemoved.dispatch(this, ComponentRemoved(it))
        }
    }

    fun removeAllComponents() {
        for (index in 0..MAX_COMPONENTS) {
            components[index] = null
            componentBits[index] = false
        }
        Pool.updateFamilyMempership(this, AllComponentsRemoved)
    }

    operator fun plusAssign(component: Component) = add(component)

    @Suppress("UNUSED_PARAMETER")
    inline operator fun <reified T : Component> minusAssign(componentClass: KClass<T>) {
        remove<T>()
    }

    override fun toString(): String {
        val name = if (name.isBlank()) "Entity_$index" else name
        val componentNames = components.asSequence()
                .filterNotNull()
                .map { it::class.simpleName }
                .toList()

        return "$name, components: $componentNames"
    }
}