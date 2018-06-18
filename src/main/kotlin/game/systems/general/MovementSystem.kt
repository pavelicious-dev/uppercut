package game.systems.general

import ecs.Entity
import ecs.ExecuteSystem
import ecs.Pool
import ecs.ReactiveSystem
import game.components.Collider
import game.components.Position
import game.components.Size
import game.components.Velocity
import generated.*
import javafx.geometry.BoundingBox
import javafx.geometry.Bounds

class MovementSystem(val bounds: Bounds) : ReactiveSystem, ExecuteSystem {
    override val entities: List<Entity>
        get() = Pool.family(Position::class, Velocity::class, Size::class, Collider::class)

    override fun execute(deltaTime: Double) {
        for (entity in entities) {
            val pos = entity.position
            val velocity = entity.velocity
            val size = entity.size
            val collider = entity.collider

            pos.x += velocity.horizontal * deltaTime
            pos.y += velocity.vertical * deltaTime

            collider.bounds = BoundingBox(pos.x, pos.y, size.width, size.height)
            if (!bounds.intersects(collider.bounds) && !entity.isPlayer)
                entity.isOffScreen = true
        }
    }
}