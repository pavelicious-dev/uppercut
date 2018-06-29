package game.components

import ecs.Component

data class Position(var x: Double = 0.0,
                    var y: Double = 0.0) : Component()