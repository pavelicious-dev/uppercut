package de.ppproductions.engine

import de.ppproductions.ecs.Component
import de.ppproductions.engine.util.Settings
import de.ppproductions.engine.util.geometry.Polygon
import de.ppproductions.engine.util.geometry.Vector2
import java.util.*


data class Collider(var shape: Polygon) : Component() {
    val collisions: BitSet = BitSet(Settings.MAX_COMPONENTS)

    override fun toString(): String =
            "Collider(shape=Polygon(points: ${shape.points.size}))"
}


data class Transform(var position: Position = Vector2.zero,
                     var rotation: Double = 0.0,
                     var scale: Double = 1.0) : Component()


data class Movement(var speed: Double = 1.0,
                    var velocity: Velocity = Vector2.zero,
                    var canMove: Boolean = true) : Component()


data class Sprite(var fileName: String = "",
                  var size: Size = Vector2.one) : Component()


typealias Position = Vector2
typealias Velocity = Vector2
typealias Size = Vector2