package game.systems

import ecs.*
import game.components.*
import generated.*

object SubtractHealthWhenReceivedDamage : ReactiveSystem, ExecuteSystem {
    override val entities: List<Entity>
        get() = Pool.family(Health::class)

    override fun execute(deltaTime: Double) {
        for (entity in entities)
            entity.onComponentAdded += damageHandler
    }

    private val damageHandler: EventListener<ComponentAdded> = { source, args ->
        when {
            args.component is Damage -> {
                val entity = source as Entity
                val damage = args.component
                val health = entity.health

                val newHealth = health.value - damage.value
                entity.health = health.copy(value = newHealth)

                if (entity.health.value <= 0)
                    entity.health.onDeath.dispatch(entity, Death)
                else
                    entity.health.onDamageReceived.dispatch(entity, DamageReceived(damage.value))
            }
        }
    }
}