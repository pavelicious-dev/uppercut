package de.ppproductions.game.components

import de.ppproductions.engine.components.Position
import de.ppproductions.ecs.Component

data class Target(val position: Position = Position()) : Component()