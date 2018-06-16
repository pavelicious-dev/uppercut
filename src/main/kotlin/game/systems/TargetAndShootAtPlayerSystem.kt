package game.systems

import ecs.Entity
import ecs.ExecuteSystem
import ecs.Pool
import ecs.ReactiveSystem
import game.components.*
import game.util.Utils
import generated.rotation
import generated.shooter

object TargetAndShootAtPlayerSystem : ReactiveSystem, ExecuteSystem {
    override val entities: List<Entity>
        get() = Pool.family(Enemy::class, Shooter::class, Position::class, Rotation::class)

    private val player = Pool.family(Player::class).single()

    override fun execute(deltaTime: Double) {
        for (entity in entities) {
            with (entity.rotation) {
                degrees = Utils.angleBetween(entity.get(), player.get())
            }
            with (entity.shooter) {
                target = player.get()
                if (canShoot)
                    entity.add<Shooting> {}
            }
        }
    }
}