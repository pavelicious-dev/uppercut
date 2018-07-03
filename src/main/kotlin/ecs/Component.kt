package ecs

import kotlin.reflect.KClass


@Target(AnnotationTarget.CLASS)
@Repeatable
annotation class Requires(val component: KClass<out Component>)


abstract class Component {

    lateinit var owner: Entity

    companion object {
        val onComponentAdded: Event<ComponentAdded> = Event()
        val onComponentsAdded: Event<ComponentsAdded> = Event()
        val onComponentRemoved: Event<ComponentRemoved> = Event()
        val onComponentReplaced: Event<ComponentReplaced> = Event()
        val onComponentsReplaced: Event<ComponentsReplaced> = Event()
    }
}


interface ComponentArguments : Event.Arguments


data class ComponentAdded(
        val entity: Entity,
        val component: Component) : ComponentArguments


data class ComponentsAdded(
        val entity: Entity,
        val components: List<Component> ) : ComponentArguments


data class ComponentRemoved(
        val entity: Entity,
        val component: Component) : ComponentArguments


data class ComponentReplaced(
        val entity: Entity,
        val old: Component,
        val new: Component) : ComponentArguments


data class ComponentsReplaced(
        val entity: Entity,
        val old: List<Component>,
        val new: List<Component>) : ComponentArguments
