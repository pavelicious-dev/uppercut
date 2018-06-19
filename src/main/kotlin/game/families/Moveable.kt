package game.families

import ecs.Family
import game.components.Position
import game.components.Speed
import game.components.Velocity

object Moveable : Family(null, Position::class, Velocity::class, Speed::class)