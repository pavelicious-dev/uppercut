package game.systems

import ecs.*
import game.components.ToKill

object DestroyOffScreenEntities : EventSystem<ComponentArguments> {
    override val event: Event<ComponentArguments>
        get() = ComponentEvents.onComponentAdded

    override fun handle(arguments: ComponentArguments) {
        if (arguments.component is ToKill)
            arguments.entity.destroy()
    }
}