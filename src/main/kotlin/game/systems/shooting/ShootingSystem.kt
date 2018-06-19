package game.systems.shooting

import ecs.*
import game.components.*
import game.util.Utils
import generated.*
import java.util.*
import kotlin.concurrent.schedule

object ShootingSystem : EventSystem<ShotFired> {
    override val event: Event<ShotFired>
        get() = Shooter.onShotFired

    override val filter: EventFilter<ShotFired>
        get() = { true }

    override fun handle(args: ShotFired) {
        spawnProjectile(args.entity)

        val shooter = args.entity.shooter
        shooter.canShoot = false
        Timer().schedule(shooter.cooldown, {
            shooter.canShoot = true
            Shooter.onCooldownFinished.dispatch(CooldownFinished(args.entity))
        })
    }

    private fun spawnProjectile(entity: Entity) {
        Pool.entity {
            val image = if (entity.isPlayer) "laser-blue.png" else "laser-red.png"
            sprite = Sprite(image)
            size = Size(4.5, 18.5)

            isProjectile = true
            isPlayer = entity.isPlayer
            isEnemy = entity.isEnemy

            position = entity.position.copy()
            rotation = entity.rotation.copy()

            addCollider {  }
            damage = Damage(value = if (entity.isPlayer) 3 else 1)

            // TODO refactor into Speed component or something
            val speed = if (entity.isPlayer) 200.0 else 100.0

            val direction = Utils.normalizedDirection(position, entity.shooter.target)
            velocity = Velocity(direction.x * speed, direction.y * speed)
        }
    }
}