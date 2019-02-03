package de.ppproductions.engine

import de.ppproductions.ecs.Component
import de.ppproductions.ecs.Entity
import de.ppproductions.ecs.Event
import de.ppproductions.ecs.System
import de.ppproductions.engine.util.geometry.Vector2
import javafx.scene.input.KeyCode
import java.util.*


data class ComponentAdded(val component: Component) : Event.Arguments
data class ComponentRemoved(val component: Component) : Event.Arguments


data class EntityAdded(val entity: Entity) : Event.Arguments
data class EntityRemoved(val entity: Entity) : Event.Arguments


data class SystemAdded(val system: System) : Event.Arguments
data class SystemRemoved(val system: System) : Event.Arguments


data class MouseClicked(val pos: Vector2) : Event.Arguments
data class MouseMoved(val from: Vector2, val to: Vector2) : Event.Arguments

data class KeyPressed(val key: KeyCode) : Event.Arguments
data class KeyReleased(val key: KeyCode) : Event.Arguments


data class AddedToFamily(val entityId: Int, val family: BitSet) : Event.Arguments
data class RemovedFromFamily(val entityId: Int, val family: BitSet) : Event.Arguments


data class CollisionEnter(val source: Collider, val other: Collider) : Event.Arguments
data class CollisionStay(val source: Collider, val other: Collider) : Event.Arguments
data class CollisionExit(val source: Collider, val other: Collider) : Event.Arguments