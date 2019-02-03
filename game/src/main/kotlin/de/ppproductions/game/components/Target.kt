package de.ppproductions.game.components

import de.ppproductions.ecs.Component
import de.ppproductions.engine.Position
import de.ppproductions.engine.util.geometry.Vector2

data class Target(val position: Position = Vector2.zero) : Component()