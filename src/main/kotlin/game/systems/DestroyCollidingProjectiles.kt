package game.systems

import ecs.*
import game.components.Collider
import game.components.CollisionEnter
import game.components.Projectile
import generated.collider
import generated.isEnemy
import generated.isPlayer
import generated.isProjectile

object DestroyCollidingProjectiles : ReactiveSystem, CleanupSystem {
    override val entities: List<Entity>
        get() = Pool.family(Projectile::class, Collider::class)

    override fun cleanup() {
        for (entity in entities) {
            val collider = entity.collider
            collider.onCollisionEnter += collisionEventHandler
        }
    }

    private val collisionEventHandler: EventListener<CollisionEnter> = { source, args ->
        val entity = source as Entity
        val other = args.source

        when {
            !other.isProjectile -> {
                if ((entity.isPlayer && !other.isPlayer) || (entity.isEnemy && !other.isEnemy))
                    entity.destroy()
            }
        }
    }
}