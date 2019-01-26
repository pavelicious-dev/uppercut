package de.ppproductions.game.components

import de.ppproductions.ecs.Component
import de.ppproductions.ecs.Entity
import de.ppproductions.ecs.Event

data class Shooter(val cooldown: Double = 1.0) : Component()

data class ShotFired(val entity: Entity) : Event.Arguments
