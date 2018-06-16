package game.families

import ecs.Family
import game.components.Position
import game.components.Rotation
import game.components.Size
import game.components.Sprite

object Renderable : Family(null,
        Sprite::class,
        Position::class,
        Size::class,
        Rotation::class)