package game.systems

import ecs.Entity
import ecs.ExecuteSystem
import ecs.Pool
import ecs.ReactiveSystem
import game.components.Position
import game.components.Size
import game.components.Velocity
import generated.*
import javafx.geometry.Bounds

class MovementSystem(val bounds: Bounds) : ReactiveSystem, ExecuteSystem {
    override val entities: List<Entity>
        get() = Pool.family(Position::class, Velocity::class, Size::class)

    override fun execute(deltaTime: Double) {
        for (entity in entities) {
            val pos = entity.position
            val velocity = entity.velocity
            val size = entity.size

            pos.x += velocity.horizontal * deltaTime
            pos.y += velocity.vertical * deltaTime

            if (!bounds.intersects(pos.x, pos.y, size.width, size.height) && !entity.isPlayer)
                entity.markAsOffScreen()
        }
    }
}