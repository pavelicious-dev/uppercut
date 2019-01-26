package de.ppproductions.game.components

import de.ppproductions.ecs.Component
import de.ppproductions.ecs.Entity
import de.ppproductions.ecs.Event


data class Health(val value: Int = 0, val maxValue: Int = value) : Component()

data class DamageReceived(val entity: Entity, val damage: Int) : Event.Arguments

data class Death(val entity: Entity) : Event.Arguments

