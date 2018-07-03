package game.components

import ecs.Component
import ecs.Entity
import ecs.Event

data class CooldownFinished(val entity: Entity) : Event.Arguments

data class Cooldown(val millis: Long = 1000L) : Component() {
    companion object {
        val onCooldownFinished: Event<CooldownFinished> = Event()
    }
}