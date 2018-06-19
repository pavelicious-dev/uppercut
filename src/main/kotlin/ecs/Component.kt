package ecs

interface Component {

    companion object {
        val onComponentAdded: Event<ComponentArguments> = Event()
        val onComponentReplaced: Event<ComponentArguments> = Event()
        val onComponentRemoved: Event<ComponentArguments> = Event()
    }
}


data class ComponentArguments(
        val entity: Entity,
        val component: Component) : Event.Arguments
