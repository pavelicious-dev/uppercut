package game.systems

import ecs.Entity
import ecs.ExecuteSystem
import ecs.Pool
import ecs.ReactiveSystem
import game.components.OffScreen
import game.components.Position
import game.components.Size
import game.components.Velocity
import generated.markAsOffScreen
import javafx.geometry.Bounds

class MovementSystem(val bounds: Bounds) : ReactiveSystem, ExecuteSystem {
    override val entities: List<Entity>
        get() = Pool.family(Position::class, Velocity::class, Size::class)

    override fun execute(deltaTime: Double) {
        for (entity in entities) {
            val position = entity.get<Position>()
            val velocity = entity.get<Velocity>()
            val size = entity.get<Size>()

            position.x += velocity.horizontal * deltaTime
            position.y += velocity.vertical * deltaTime

            if (!bounds.intersects(position.x, position.y, size.width, size.height))
                entity.markAsOffScreen()
        }
    }
}