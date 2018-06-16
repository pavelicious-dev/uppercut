package game.components

import ecs.Component
import ecs.Entity

data class Collision(var source: Entity? = null) : Component