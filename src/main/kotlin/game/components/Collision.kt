package game.components

import ecs.Component
import ecs.Entity
import ecs.Event

data class Collision(val with: Entity) : Component() {

    companion object {
        val onCollisionEnter: Event<CollisionArguments> = Event()
        val onCollisionStay: Event<CollisionArguments> = Event()
        val onCollisionExit: Event<CollisionArguments> = Event()
    }
}

data class CollisionArguments(val source: Entity, val other: Entity) : Event.Arguments
