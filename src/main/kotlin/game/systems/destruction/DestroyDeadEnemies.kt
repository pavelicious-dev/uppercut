package game.systems.destruction

import ecs.Event
import ecs.EventFilter
import ecs.destroy
import ecs.systems.EventSystem
import game.components.Death
import game.components.Health
import generated.isEnemy

object DestroyDeadEnemies : EventSystem<Death>() {
    override val event: Event<Death>
        get() = Health.onDeath

    override val filter: EventFilter<Death>
        get() = { args -> args.entity.isEnemy }

    override fun handle(args: Death) {
        args.entity.destroy()
    }
}