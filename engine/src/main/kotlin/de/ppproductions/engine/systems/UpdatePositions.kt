package de.ppproductions.engine.systems

import de.ppproductions.ecs.*
import de.ppproductions.engine.components.Position
import de.ppproductions.engine.components.Velocity
import kotlin.reflect.KClass


class UpdatePositions(world: World) : ComponentProcessor(world) {
    override val family: ComponentFamily
        get() = world.family(Position::class, Velocity::class)

    override fun processComponents(group: ComponentGroup, deltaTime: Double) {
        val (pos: Position, vel: Velocity) = group

        pos.x += vel.horizontal * deltaTime
        pos.y += vel.vertical * deltaTime

//        if (entity.hasCollider && entity.hasSize)
//            updateColliderAndCheckIfOffscreen(entity)
    }

    // TODO(update collider positions of moving entities in another system)

//    private fun updateColliderAndCheckIfOffscreen(entity: Entity) {
//        entity.collider = Collider(
//                position = entity.position.copy(),
//                size = entity.size.copy())
//
//        if (!entity.collider.bounds.collidesWith(WORLD_BOUNDS))
//            entity.isToKill = true
//    }
}