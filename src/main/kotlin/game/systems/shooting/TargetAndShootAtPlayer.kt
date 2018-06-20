package game.systems.shooting

import ecs.Entity
import ecs.Pool
import ecs.systems.EntitySystem
import game.PLAYER_ENTITY
import game.components.Shooter
import game.components.ShotFired
import game.components.Target
import game.families.ShootingEnemy
import game.util.angleBetween
import generated.hasCooldown
import generated.position
import generated.rotation
import generated.target

object TargetAndShootAtPlayer : EntitySystem() {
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
