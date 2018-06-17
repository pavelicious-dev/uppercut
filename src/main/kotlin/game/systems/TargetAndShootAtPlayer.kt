package game.systems

import ecs.Entity
import ecs.ExecuteSystem
import ecs.Pool
import ecs.ReactiveSystem
import game.components.*
import game.util.Utils
import generated.position
import generated.rotation
import generated.shooter

object TargetAndShootAtPlayer : ReactiveSystem, ExecuteSystem {
    override val entities: List<Entity>
        get() = Pool.family(Enemy::class, Shooter::class, Position::class, Rotation::class)

    private val player by lazy { Pool.family(Player::class).single() }

    override fun execute(deltaTime: Double) {
        for (entity in entities) {
            with(entity) {
                rotation.degrees = Utils.angleBetween(position, player.position)
                shooter.target = player.position
                if (shooter.canShoot)
                    shooter.onShotFired.dispatch(this, ShotFired)
            }
        }
    }
}