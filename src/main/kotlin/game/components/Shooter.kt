package game.components

import ecs.Component
import ecs.Entity
import ecs.Event

data class Shooter(var cooldown: Long = 1000L,
                   var canShoot: Boolean = true,
                   var target: Position = Position()) : Component {

    companion object {
        val onShotFired: Event<ShotFired> = Event()
        val onCooldownFinished: Event<CooldownFinished> = Event()
    }
}


data class ShotFired(val entity: Entity) : Event.Arguments

data class CooldownFinished(val entity: Entity) : Event.Arguments
