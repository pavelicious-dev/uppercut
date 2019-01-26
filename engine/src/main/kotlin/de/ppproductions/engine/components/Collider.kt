package de.ppproductions.engine.components

import de.ppproductions.ecs.Component
import de.ppproductions.ecs.Event
import de.ppproductions.engine.util.Settings
import javafx.scene.shape.Rectangle
import java.util.*

data class Collider(var position: Position = Position(),
                    var size: Size = Size(),
                    var rotation: Rotation = Rotation()) : Component() {

    val collisions: BitSet = BitSet(Settings.MAX_COMPONENTS)

    val bounds: Rectangle
        get() {
            val rect = Rectangle(
                    position.x - size.width / 2,
                    position.y - size.height / 2,
                    size.width,
                    size.height)

            rect.rotate = rotation.degrees
            return rect
        }
}


data class CollisionEnter(val source: Collider, val other: Collider) : Event.Arguments

data class CollisionStay(val source: Collider, val other: Collider) : Event.Arguments

data class CollisionExit(val source: Collider, val other: Collider) : Event.Arguments
