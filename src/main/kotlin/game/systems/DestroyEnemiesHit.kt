package game.systems

import ecs.*
import game.components.*
import generated.*

object DestroyEnemiesHit : ReactiveSystem, CleanupSystem {
    override val entities: List<Entity>
        get() = Pool.family(Collider::class)

    override fun cleanup() {
        for (entity in entities) {
            val collider = entity.collider
            if (!collider.onCollisionEnter.hasListener(collisionEventHandler))
                collider.onCollisionEnter += collisionEventHandler
        }
    }

    private val collisionEventHandler: EventListener<CollisionEnter> = { source, args ->
        val entity1 = source as Entity
        val entity2 = args.source

        when {
            entity1.isEnemy -> if (entity2.isProjectile && entity2.isPlayer) {
                entity1.destroy()
                entity2.destroy()
            }
        }
    }
}