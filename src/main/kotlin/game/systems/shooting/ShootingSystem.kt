package game.systems.shooting

import ecs.*
import ecs.systems.EventSystem
import game.components.*
import game.prefabs.Bullet
import game.util.center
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
        val bullet = Pool.entity fromPrefab Bullet
        with(bullet) {
            sprite = Sprite(fileName = if (entity.isPlayer) "laser-blue.png" else "laser-red.png")
            position = center(entity.position, entity.size)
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