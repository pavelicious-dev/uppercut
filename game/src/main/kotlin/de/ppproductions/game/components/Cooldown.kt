package de.ppproductions.game.components

import de.ppproductions.ecs.Component
import de.ppproductions.ecs.Entity
import de.ppproductions.ecs.Event

data class Cooldown(val seconds: Double = 1.0) : Component()

data class CooldownFinished(val entity: Entity) : Event.Arguments
