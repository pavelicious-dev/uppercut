package ecs

interface Component {

    companion object {
        val onComponentAdded: Event<ComponentAdded> = Event()
        val onComponentReplaced: Event<ComponentReplaced> = Event()
        val onComponentRemoved: Event<ComponentRemoved> = Event()
        val onComponentsAdded: Event<ComponentsAdded> = Event()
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
