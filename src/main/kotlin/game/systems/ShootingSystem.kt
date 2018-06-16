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
            if (!entity.onComponentAdded.hasListener(shotEventHandler))
                entity.onComponentAdded += shotEventHandler
        }
    }

    private val shotEventHandler: EventListener<ComponentAdded> = { source, args ->
        if (args.component is Shooting) {
            val entity = source as Entity
            entity.isShooting = false

            spawnProjectile(entity)
            handleCooldown(entity.get())
        }
    }

    private fun spawnProjectile(entity: Entity) {
        val position = entity.get<Position>()
        val rotation = entity.get<Rotation>()
        val shooter = entity.get<Shooter>()

        Pool.entity {
            add<Sprite> {
                fileName = if (entity.isPlayer) "laser-blue.png" else "laser-red.png"
            }
            add<Size> {
                width = 4.5
                height = 18.5
            }
            isProjectile = true
            isPlayer = entity.isPlayer

            addCollider {  }

            add<Position> {
                x = position.x
                y = position.y
            }
            add<Rotation> {
                degrees = rotation.degrees
            }

            // TODO refactor into Speed component or something
            val speed = if (entity.isPlayer) 200.0 else 100.0
            val direction = Utils.normalizedDirection(position, shooter.target)
            add<Velocity> {
                horizontal = direction.x * speed
                vertical = direction.y * speed
            }
        }
    }

    private fun handleCooldown(shooter: Shooter) {
        shooter.canShoot = false
        Timer().schedule(shooter.cooldown, {
            shooter.canShoot = true
        })
    }
}