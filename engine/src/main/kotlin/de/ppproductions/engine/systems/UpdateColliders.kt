package de.ppproductions.engine.systems

import de.ppproductions.ecs.ComponentFamily
import de.ppproductions.ecs.ComponentGroup
import de.ppproductions.ecs.ComponentProcessor
import de.ppproductions.ecs.World
import de.ppproductions.engine.Collider
import de.ppproductions.engine.Transform

class UpdateColliders(world: World) : ComponentProcessor(world) {
    override val family: ComponentFamily
        get() = world.family(Transform::class, Collider::class)

    override fun processComponents(group: ComponentGroup, deltaTime: Double) {
        val (transform: Transform, collider: Collider) = group
        with(collider.shape) {
            translate(transform.position)
            rotate(transform.rotation)
            scale(transform.scale)
        }
    }
}