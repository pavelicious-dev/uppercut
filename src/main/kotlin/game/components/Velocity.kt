package game.components

import ecs.Component

data class Velocity(var horizontal: Double = 0.0,
                    var vertical: Double = 0.0) : Component()