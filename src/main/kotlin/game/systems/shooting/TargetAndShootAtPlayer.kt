package game.systems.shooting

import ecs.*
import game.PLAYER_ENTITY
import game.components.*
import game.components.Target
import game.families.ShootingEnemy
import game.util.angleBetween
import generated.*

object TargetAndShootAtPlayer : IterateSystem {
    override val entities: List<Entity>
        get() = Pool.family(ShootingEnemy)

    private val player = PLAYER_ENTITY

    override fun processEntity(entity: Entity, deltaTime: Double) {
        with(entity) {
            rotation.degrees = angleBetween(position, player.position)
            target = Target(player.position)
            if (!hasCooldown)
                Shooter.onShotFired.dispatch(ShotFired(this))
        }
    }
}
