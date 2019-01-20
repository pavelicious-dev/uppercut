package game.systems.health

import ecs.Event
import ecs.EventFilter
import ecs.systems.EventSystem
import game.components.DamageReceived
import game.components.Death
import game.components.Health
import generated.hasHealth
import generated.health

object SubtractHealthWhenReceivedDamage : EventSystem<DamageReceived>() {
    override val event: Event<DamageReceived>
        get() = Health.onDamageReceived

    override val filter: EventFilter<DamageReceived>
        get() = { args -> args.entity.hasHealth }

    override fun handle(args: DamageReceived) {
        val health = args.entity.health
        val newHealth = health.value - args.damage

        if (newHealth <= 0)
            Health.onDeath.dispatch(Death(args.entity))
        if (newHealth >= 0)
            args.entity.health = health.copy(value = newHealth)
    }
}