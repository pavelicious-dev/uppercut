package game.components

import ecs.Component
import ecs.Event

sealed class HealthArguments : Event.Arguments
data class DamageReceived(val value: Int) : HealthArguments()
object Death : HealthArguments()

data class Health(val value: Int = 0,
                  val maxValue: Int = value,
                  val onDamageReceived: Event<DamageReceived> = Event(),
                  val onDeath: Event<Death> = Event()) : Component