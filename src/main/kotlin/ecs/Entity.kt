package ecs

import java.util.*
import kotlin.reflect.KClass
import kotlin.reflect.full.createInstance

sealed class EntityArguments : Event.Arguments

data class EntityAdded(val entity: Entity) : EntityArguments()
data class EntityRemoved(val entity: Entity) : EntityArguments()

class Entity internal constructor(val index: Int) {

    var name: String = ""
    val components: Array<Component?> = arrayOfNulls(MAX_COMPONENTS)
    val componentBits: BitSet = BitSet(MAX_COMPONENTS)

    val onComponentAdded: Event<ComponentAdded> = Event()
    val onComponentRemoved: Event<ComponentRemoved> = Event()
    val onComponentReplaced: Event<ComponentReplaced> = Event()


    init {
        onComponentAdded += { _, arguments ->
            componentBits[Mapper.indexFor(arguments.component::class)] = true }
        onComponentRemoved += { _, arguments ->
            componentBits[Mapper.indexFor(arguments.component::class)] = false }
    }

    fun add(component: Component) {
        val componentIndex = Mapper.indexFor(component::class)
        val componentSlot = components[componentIndex]
        if (componentSlot != null) {
            val arguments = ComponentReplaced(componentSlot, component)
            onComponentReplaced.dispatch(this, arguments)
        } else {
            onComponentAdded.dispatch(this, ComponentAdded(component))
        }
        components[componentIndex] = component
    }

    inline fun <reified T : Component> add(init: T.() -> Unit) {
        val component = T::class.createInstance()
        component.apply(init)
        add(component)
    }

    inline fun <reified T : Component> has(): Boolean {
        val componentIndex = Mapper.indexFor(T::class)
        return components[componentIndex] != null
    }

    inline fun <reified T : Component> get(): T {
        val componentIndex = Mapper.indexFor(T::class)
        return components[componentIndex] as T
    }

    inline fun <reified T : Component> remove() {
        val componentIndex = Mapper.indexFor(T::class)
        val component = components[componentIndex]
        component?.let {
            onComponentRemoved.dispatch(this, ComponentRemoved(it))
            components[componentIndex] = null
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
                .mapNotNull { it::class.simpleName }
                .toList()

        return "$name, components: $componentNames"
    }

    companion object {
        var MAX_COMPONENTS: Int = 16
    }
}