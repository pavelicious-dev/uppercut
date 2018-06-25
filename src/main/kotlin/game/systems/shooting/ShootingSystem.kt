package game.systems.shooting

import ecs.Entity
import ecs.Event
import ecs.EventFilter
import ecs.fromPrefab
import ecs.systems.EventSystem
import game.components.*
import game.prefabs.Bullet
import game.util.normalizedDirection
import generated.*

object ShootingSystem : EventSystem<ShotFired>() {
    override val event: Event<ShotFired>
        get() = Shooter.onShotFired

    override val filter: EventFilter<ShotFired>
        get() = { true }

    override fun handle(args: ShotFired) {
        spawnProjectile(args.entity)

        val shooter = args.entity.shooter
        args.entity.cooldown = Cooldown(shooter.cooldown)
    }

    private fun spawnProjectile(entity: Entity) {
        val bullet = Entity fromPrefab Bullet
        with(bullet) {
            // TODO(refactor into prefab somehow)
            sprite = Sprite(fileName = if (entity.isPlayer) "laser-blue.png" else "laser-red.png")
            size = if (entity.isPlayer) Size(4.5, 18.5) else Size(6.5, 18.5)
            speed = Speed(unitsPerSecond = if (entity.isPlayer) 250.0 else 150.0)

            position = entity.position
            rotation = entity.rotation.copy()
            damage = entity.damage.copy()
            isPlayer = entity.isPlayer
            isEnemy = entity.isEnemy

            val direction = normalizedDirection(position, entity.target.position)
            velocity = Velocity(
                    horizontal = direction.x * speed.unitsPerSecond,
                    vertical = direction.y * speed.unitsPerSecond)
        }
    }
}