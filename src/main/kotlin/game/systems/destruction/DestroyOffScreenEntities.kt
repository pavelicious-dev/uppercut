package game.systems.destruction

import ecs.*
import ecs.systems.EventSystem
import game.components.ToKill
import generated.isEnemy
import generated.isPlayer
import generated.isProjectile

object DestroyOffScreenEntities : EventSystem<ComponentAdded>() {
    override val event: Event<ComponentAdded>
        get() = Component.onComponentAdded

    override val filter: EventFilter<ComponentAdded>
        get() = { true }

    override fun handle(args: ComponentAdded) {
        if (args.component is ToKill && !(args.entity.isPlayer and !args.entity.isProjectile))
            args.entity.destroy()
    }
}