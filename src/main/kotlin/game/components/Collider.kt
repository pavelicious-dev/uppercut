package game.components

import ecs.Component
import ecs.Entity
import ecs.Event
import javafx.geometry.BoundingBox
import javafx.geometry.Bounds

data class Collider(var bounds: Bounds = BoundingBox(0.0, 0.0, 0.0, 0.0)) : Component


data class Collision(val source: Entity, val other: Entity) : Event.Arguments


object CollisionEvents {
    val onCollisionEnter: Event<Collision> = Event()
    val onCollisionExit: Event<Collision> = Event()
}
