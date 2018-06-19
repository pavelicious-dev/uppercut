package game.families

import ecs.Family
import game.components.Collider
import game.components.Size

object PhysicsObject : Family(Moveable, Size::class, Collider::class)