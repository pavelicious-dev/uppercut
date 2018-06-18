package game.systems.health

import ecs.*
import game.components.*
import generated.*

object ApplyDamageWhenHit : EventSystem<Collision> {
    override val event: Event<Collision>
        get() = CollisionEvents.onCollisionEnter

    override fun handle(arguments: Collision) {
        val damagable = arguments.source.isDamagable && arguments.other.isProjectile
        val enemies = arguments.source.isEnemy && arguments.other.isEnemy
        val friends = arguments.source.isPlayer && arguments.other.isPlayer

        if (damagable && !enemies && !friends) {
            HealthEvents.onDamageReceived.dispatch(DamageReceived(arguments.source, arguments.other.damage.value))
            arguments.other.destroy()
        }
    }
}