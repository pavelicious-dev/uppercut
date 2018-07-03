package game.components

import ecs.Component

data class Target(val position: Position = Position()) : Component()