package game.systems.health

import ecs.Event
import ecs.EventFilter
import ecs.destroy
import ecs.systems.EventSystem
import game.components.*
import generated.*

object ApplyDamageWhenHit : EventSystem<CollisionArguments>() {
    override val event: Event<CollisionArguments>
        get() = Collision.onCollisionEnter

    override val filter: EventFilter<CollisionArguments>
        get() = { args ->
            val damagable = args.source.isDamagable && args.other.isProjectile
            val enemies = args.source.isEnemy && args.other.isEnemy
            val friends = args.source.isPlayer && args.other.isPlayer

            damagable && !enemies && !friends
        }

    override fun handle(args: CollisionArguments) {
        Health.onDamageReceived.dispatch(DamageReceived(args.source, args.other.damage.value))
        args.other.destroy()
    }
}