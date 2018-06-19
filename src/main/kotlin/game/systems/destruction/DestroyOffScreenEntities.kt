package game.systems.destruction

import ecs.*
import game.components.OffScreen

object DestroyOffScreenEntities : EventSystem<ComponentArguments> {
    override val event: Event<ComponentArguments>
        get() = Component.onComponentAdded

    override val filter: EventFilter<ComponentArguments>
        get() = { true }

    override fun handle(args: ComponentArguments) {
        if (args.component is OffScreen)
            args.entity.destroy()
    }
}