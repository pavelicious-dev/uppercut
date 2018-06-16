package game.components

import ecs.Component
import ecs.Entity
import ecs.Event
import javafx.geometry.BoundingBox
import javafx.geometry.Bounds

sealed class CollisionArguments : Event.Arguments

data class CollisionEnter(val source: Entity) : CollisionArguments()
data class CollisionExit(val source: Entity) : CollisionArguments()

data class Collider(var bounds: Bounds = BoundingBox(0.0, 0.0, 0.0, 0.0)) : Component {

    val onCollisionEnter: Event<CollisionEnter> = Event()
    val onCollisionExit: Event<CollisionExit> = Event()
}