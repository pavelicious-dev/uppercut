package game.components

import ecs.Component
import ecs.Entity
import ecs.Event
import javafx.geometry.BoundingBox
import javafx.geometry.Bounds

data class Collider(val position: Position = Position(),
                    val size: Size = Size(),
                    var bounds: Bounds = BoundingBox(
                            position.x - size.width / 2,
                            position.y - size.height / 2,
                            size.width, size.height)) : Component {

    companion object {
        val onCollisionEnter: Event<Collision> = Event()
        val onCollisionExit: Event<Collision> = Event()
    }
}


data class Collision(val source: Entity, val other: Entity) : Event.Arguments

