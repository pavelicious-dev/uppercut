package game.systems.health

import ecs.*
import game.components.*
import generated.*

object SubtractHealthWhenReceivedDamage : EventSystem<DamageReceived> {
    override val event: Event<DamageReceived>
        get() = HealthEvents.onDamageReceived

    override fun handle(arguments: DamageReceived) {
        if (!arguments.entity.hasHealth)
            return

        val health = arguments.entity.health
        val newHealth = health.value - arguments.damage

        arguments.entity.health = health.copy(value = newHealth)

        if (newHealth <= 0)
            HealthEvents.onDeath.dispatch(Death(arguments.entity))
    }
}