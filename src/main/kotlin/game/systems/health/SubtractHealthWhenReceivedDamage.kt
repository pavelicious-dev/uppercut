package game.systems.health

import ecs.*
import game.components.*
import generated.*

object SubtractHealthWhenReceivedDamage : EventSystem<DamageReceived> {
    override val event: Event<DamageReceived>
        get() = Health.onDamageReceived

    override val filter: EventFilter<DamageReceived>
        get() = { args -> args.entity.hasHealth }

    override fun handle(args: DamageReceived) {
        val health = args.entity.health
        val newHealth = health.value - args.damage

        args.entity.health = health.copy(value = newHealth)

        if (newHealth <= 0)
            Health.onDeath.dispatch(Death(args.entity))
    }
}