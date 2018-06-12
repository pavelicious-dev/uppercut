package ecs

interface Component

sealed class ComponentArguments : Event.Arguments

data class ComponentAdded(val component: Component) : ComponentArguments()
data class ComponentRemoved(val component: Component) : ComponentArguments()
object AllComponentsRemoved : ComponentArguments()
data class ComponentReplaced(val oldComponent: Component,
                             val newComponent: Component) : ComponentArguments()