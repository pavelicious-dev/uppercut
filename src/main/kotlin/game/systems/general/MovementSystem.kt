package game.systems.general

import ecs.Entity
import ecs.ExecuteSystem
import ecs.Pool
import ecs.ReactiveSystem
import game.components.Collider
import game.components.Position
import game.families.Moveable
import generated.*
import javafx.geometry.Bounds

class MovementSystem(val bounds: Bounds) : ReactiveSystem, ExecuteSystem {
    override val entities: List<Entity>
        get() = Pool.family(Moveable)

    override fun execute(deltaTime: Double) {
        for (entity in entities) {
            val pos = entity.position
            val velocity = entity.velocity

            entity.position = Position(
                    x = pos.x + velocity.horizontal * deltaTime,
                    y = pos.y + velocity.vertical * deltaTime)

            if (entity.hasCollider && entity.hasSize)
                updateColliderAndCheckIfOffscreen(entity)
        }
    }

    private fun updateColliderAndCheckIfOffscreen(entity: Entity) {
        entity.collider = Collider(
                position = entity.position.copy(),
                size = entity.size.copy())

        if (!bounds.intersects(entity.collider.bounds))
            entity.isOffScreen = true
    }
}