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

    private val shotEventHandler: EventListener<ShotFired> = { source, args ->
        val entity = source as Entity
        val shooter = entity.shooter

        spawnProjectile(entity)

        shooter.canShoot = false
        Timer().schedule(shooter.cooldown, {
            shooter.canShoot = true
        })
    }

    private fun spawnProjectile(entity: Entity) {
        val position = entity.get<Position>()
        val rotation = entity.get<Rotation>()
        val shooter = entity.get<Shooter>()

        Pool.entity {
            addSprite {
                fileName = if (entity.isPlayer) "laser-blue.png" else "laser-red.png"
            }
            addSize{
                width = 4.5
                height = 18.5
            }
            isProjectile = true
            isPlayer = entity.isPlayer

            addCollider {  }

            addPosition {
                x = position.x
                y = position.y
            }
            addRotation {
                degrees = rotation.degrees
            }

            // TODO refactor into Speed component or something
            val speed = if (entity.isPlayer) 200.0 else 100.0
            val direction = Utils.normalizedDirection(position, shooter.target)
            addVelocity {
                horizontal = direction.x * speed
                vertical = direction.y * speed
            }
        }
    }
}