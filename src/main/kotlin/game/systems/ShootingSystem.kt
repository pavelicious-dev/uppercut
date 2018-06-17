package game.systems

import ecs.*
import ecs.EventListener
import game.components.*
import game.util.Utils
import generated.*
import java.util.*
import kotlin.concurrent.schedule

object ShootingSystem : ReactiveSystem, ExecuteSystem {
    override val entities: List<Entity>
        get() = Pool.family(Shooter::class)

    override fun execute(deltaTime: Double) {
        for (entity in entities) {
            val shooter = entity.shooter
            shooter.onShotFired += shotEventHandler
        }
    }

    private val shotEventHandler: EventListener<ShotFired> = { source, _ ->
        val entity = source as Entity
        val shooter = entity.shooter

        spawnProjectile(entity)

        shooter.canShoot = false
        Timer().schedule(shooter.cooldown, {
            shooter.canShoot = true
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