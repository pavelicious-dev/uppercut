package game.systems.health

import ecs.*
import game.components.*
import generated.*

object ApplyDamageWhenHit : EventSystem<Collision> {
    override val event: Event<Collision>
        get() = Collider.onCollisionEnter

    override val filter: EventFilter<Collision>
        get() = { args ->
            val damagable = args.source.isDamagable && args.other.isProjectile
            val enemies = args.source.isEnemy && args.other.isEnemy
            val friends = args.source.isPlayer && args.other.isPlayer

            damagable && !enemies && !friends
        }

    override fun handle(args: Collision) {
        Health.onDamageReceived.dispatch(DamageReceived(args.source, args.other.damage.value))
        args.other.destroy()
    }
}