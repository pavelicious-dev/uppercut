package game.systems

import ecs.*
import game.components.*
import generated.*

object DestroyEnemiesHit : ReactiveSystem, CleanupSystem {
    override val entities: List<Entity>
        get() = Pool.family(Collider::class, Damagable::class)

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
            entity.isEnemy -> if (other.isProjectile && other.isPlayer) {
                entity.destroy()
                other.destroy()
            }
        }
    }
}