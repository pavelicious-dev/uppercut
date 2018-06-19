package game.prefabs

import ecs.Component
import ecs.Entity
import ecs.Family
import ecs.Prefab
import game.components.*
import game.families.*


object EnemyShip : Prefab {
    override val baseFamily: Family?
        get() = PhysicsObject and Renderable and ShootingEnemy

    override val initComponents: List<Component>
        get() = listOf(
                Health(10),
                Damage(1),
                Sprite("enemy-ship.png"),
                Size(46.0, 42.0),
                Shooter(2000L),
                Speed(50.0)
        )
}