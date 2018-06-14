package game.components

import ecs.Component

data class Shooter(var cooldown: Double = 1000.0,
                   var canShoot: Boolean = true,
                   var target: Position = Position()) : Component