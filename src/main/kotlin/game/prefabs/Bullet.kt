package game.prefabs

import ecs.Component
import ecs.Family
import ecs.Prefab
import game.components.Projectile
import game.components.Size
import game.components.Speed
import game.components.Sprite
import game.families.PhysicsObject
import game.families.Renderable

object Bullet : Prefab {
    override val baseFamily: Family?
        get() = PhysicsObject and Renderable

    override val initComponents: List<Component>
        get() = listOf(
                Projectile(),
                Size(4.5, 18.5),
                Sprite("laser-blue.png"),
                Speed(200.0)
        )
}