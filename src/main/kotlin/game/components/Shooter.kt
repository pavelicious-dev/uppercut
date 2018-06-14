package game.components

import ecs.Component

data class Shooter(var cooldown: Double = 1.0,
                   var canShoot: Boolean = true,
                   var target: Position = Position()) : Component