package de.ppproductions.engine.systems

import de.ppproductions.ecs.ComponentFamily
import de.ppproductions.ecs.ComponentGroup
import de.ppproductions.ecs.ComponentProcessor
import de.ppproductions.ecs.World
import de.ppproductions.engine.components.Collider
import de.ppproductions.engine.components.Position
import de.ppproductions.engine.components.Rotation
import de.ppproductions.engine.components.Size
import de.ppproductions.engine.util.geometry.Vector2

class UpdateColliders(world: World) : ComponentProcessor(world) {
    override val family: ComponentFamily
        get() = world.family(Collider::class, Position::class, Rotation::class, Size::class)

    override fun processComponents(group: ComponentGroup, deltaTime: Double) {
        val (collider: Collider, pos: Position, rot: Rotation, size: Size) = group
        with(collider.shape) {
            translate(Vector2(pos.x, pos.y))
            rotate(rot.degrees)
        }
    }
}