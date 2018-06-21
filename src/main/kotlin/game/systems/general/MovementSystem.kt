package game.systems.general

import ecs.Entity
import ecs.Pool
import ecs.systems.EntitySystem
import game.WORLD_BOUNDS
import game.components.Collider
import game.components.Position
import game.families.Moveable
import game.util.collidesWith
import generated.*

object MovementSystem : EntitySystem() {
    override val entities: List<Entity>
        get() = Pool.family(Moveable)

    override fun processEntity(entity: Entity, deltaTime: Double) {
        val pos = entity.position
        val velocity = entity.velocity

        entity.position = Position(
                x = pos.x + velocity.horizontal * deltaTime,
                y = pos.y + velocity.vertical * deltaTime)

        if (entity.hasCollider && entity.hasSize)
            updateColliderAndCheckIfOffscreen(entity)
    }

    private fun updateColliderAndCheckIfOffscreen(entity: Entity) {
        entity.collider = Collider(
                position = entity.position.copy(),
                size = entity.size.copy())

        if (!entity.collider.bounds.collidesWith(WORLD_BOUNDS))
            entity.isToKill = true
    }
}