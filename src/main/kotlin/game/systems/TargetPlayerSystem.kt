package game.systems

import ecs.Entity
import ecs.ExecuteSystem
import ecs.Pool
import ecs.ReactiveSystem
import game.components.*
import game.util.Utils

object TargetPlayerSystem : ReactiveSystem, ExecuteSystem {
    override val entities: List<Entity>
        get() = Pool.family(Enemy::class, Shooter::class, Position::class, Rotation::class)

    private val player = Pool.family(Player::class).single()

    override fun execute(deltaTime: Double) {
        for (entity in entities) {
            with (entity.get<Shooter>()) {
                target = player.get()
            }
            with (entity.get<Rotation>()) {
                degrees = Utils.angleBetween(entity.get(), player.get())
            }
        }
    }
}