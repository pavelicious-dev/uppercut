package game.components

import ecs.Component
import ecs.Entity
import ecs.Event


data class Health(val value: Int = 0,
                  val maxValue: Int = value) : Component() {

    companion object {
        val onDamageReceived: Event<DamageReceived> = Event()
        val onDeath: Event<Death> = Event()
    }
}


data class DamageReceived(val entity: Entity, val damage: Int) : Event.Arguments

data class Death(val entity: Entity) : Event.Arguments

