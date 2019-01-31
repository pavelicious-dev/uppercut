package de.ppproductions.engine.components

import de.ppproductions.ecs.Component
import de.ppproductions.ecs.Event
import de.ppproductions.engine.util.Settings
import de.ppproductions.engine.util.geometry.Polygon
import java.util.*

data class Collider(var shape: Polygon) : Component() {
    val collisions: BitSet = BitSet(Settings.MAX_COMPONENTS)

    override fun toString(): String =
            "Collider(shape=Polygon(points: ${shape.points.size}))"
}


data class CollisionEnter(val source: Collider, val other: Collider) : Event.Arguments
data class CollisionStay(val source: Collider, val other: Collider) : Event.Arguments
data class CollisionExit(val source: Collider, val other: Collider) : Event.Arguments
