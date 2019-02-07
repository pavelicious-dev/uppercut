package de.ppproductions.engine.systems

import de.ppproductions.ecs.ComponentFamily
import de.ppproductions.ecs.ComponentGroup
import de.ppproductions.ecs.ComponentProcessor
import de.ppproductions.ecs.World
import de.ppproductions.engine.Movement
import de.ppproductions.engine.Transform


class ApplyMovement(world: World) : ComponentProcessor(world) {
    override val family: ComponentFamily
        get() = world.family(Transform::class, Movement::class)

    override fun processComponents(group: ComponentGroup, deltaTime: Double) {
        val (transform: Transform, movement: Movement) = group

        transform.position += (movement.velocity * movement.speed * deltaTime)
    }
}