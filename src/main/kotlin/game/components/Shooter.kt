package game.components

import ecs.Component
import ecs.Entity
import ecs.Event
import ecs.Requires

data class ShotFired(val entity: Entity) : Event.Arguments


@Requires(Target::class)
data class Shooter(val cooldown: Long = 1000L) : Component() {
    companion object {
        val onShotFired: Event<ShotFired> = Event()
    }
}
