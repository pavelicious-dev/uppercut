package game.prefabs

import ecs.Component
import ecs.Family
import ecs.Prefab
import game.components.*
import game.families.PhysicsObject
import game.families.Renderable

object PlayerShip : Prefab {
    override val baseFamily: Family?
        get() = PhysicsObject and Renderable

    override val initComponents: List<Component>
        get() = listOf(
                Player(),
                Health(20),
                Damage(3),
                Damagable(),
                Sprite("player-ship.png"),
                Size(56.0, 38.0),
                Shooter(200L),
                Speed(80.0))
}