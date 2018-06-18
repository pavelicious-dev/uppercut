package game.systems.destruction

import ecs.*
import game.components.OffScreen

object DestroyOffScreenEntities : EventSystem<ComponentArguments> {
    override val event: Event<ComponentArguments>
        get() = ComponentEvents.onComponentAdded

    override fun handle(arguments: ComponentArguments) {
        if (arguments.component is OffScreen)
            arguments.entity.destroy()
    }
}