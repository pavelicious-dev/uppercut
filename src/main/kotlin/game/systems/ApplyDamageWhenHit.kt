package game.systems

import ecs.*
import game.components.*
import generated.*

object ApplyDamageWhenHit : ReactiveSystem, ExecuteSystem {
    override val entities: List<Entity>
        get() = Pool.family(Collider::class, Damagable::class)

    override fun execute(deltaTime: Double) {
        for (entity in entities) {
            val collider = entity.collider
            collider.onCollisionEnter += collisionEventHandler
        }
    }

    private val collisionEventHandler: EventListener<CollisionEnter> = { source, args ->
        val entity = source as Entity
        val other = args.source

        when {
            other.isProjectile -> {
                if ((entity.isEnemy && !other.isEnemy) || (entity.isPlayer && !other.isPlayer))
                    entity.damage = other.damage.copy()
            }
        }
    }
}