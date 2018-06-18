package ecs

interface Component


data class ComponentArguments(
        val entity: Entity,
        val component: Component) : Event.Arguments


object ComponentEvents {
    val onComponentAdded: Event<ComponentArguments> = Event()
    val onComponentReplaced: Event<ComponentArguments> = Event()
    val onComponentRemoved: Event<ComponentArguments> = Event()
}
