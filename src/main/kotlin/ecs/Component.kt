package ecs

interface Component {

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
