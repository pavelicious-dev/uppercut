package game.systems.destruction

import ecs.*
import game.components.OffScreen

object DestroyOffScreenEntities : EventSystem<ComponentAdded> {
    override val event: Event<ComponentAdded>
        get() = Component.onComponentAdded

    override val filter: EventFilter<ComponentAdded>
        get() = { true }

    override fun handle(args: ComponentAdded) {
        if (args.component is OffScreen)
            args.entity.destroy()
    }
}