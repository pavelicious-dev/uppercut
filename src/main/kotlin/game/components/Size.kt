package game.components

import ecs.Component

data class Size(var width: Double = 0.0,
                var height: Double = 0.0) : Component()