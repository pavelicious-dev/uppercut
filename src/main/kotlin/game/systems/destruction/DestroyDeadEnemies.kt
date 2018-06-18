package game.systems.destruction

import ecs.Event
import ecs.EventSystem
import ecs.destroy
import game.components.Death
import game.components.HealthEvents

object DestroyDeadEnemies : EventSystem<Death> {
    override val event: Event<Death>
        get() = HealthEvents.onDeath

    override fun handle(arguments: Death) {
        arguments.entity.destroy()
    }
}