package de.ppproductions.game.systems

import de.ppproductions.codegen.*
import de.ppproductions.ecs.TimedSystem
import de.ppproductions.ecs.World
import de.ppproductions.engine.components.Position
import de.ppproductions.engine.util.Random
import de.ppproductions.engine.util.Settings

class SpawnEnemySystem(world: World) : TimedSystem(world) {
    override val period: Double
        get() = 3.0

    override fun tick() {
        val enemy = world.entity {
            addPosition {
                x = Random.range(0.0, Settings.SCREEN_BOUNDS.width)
                y = Random.range(0.0, Settings.SCREEN_BOUNDS.height)
            }
            addVelocity {
                horizontal = Random.range(-10.0, 10.0)
                vertical = Random.range(-10.0, 10.0)
            }
            addSprite { fileName = "enemy-ship.png" }
            addSize { width = 46.5; height = 42.0 }
            addRotation { degrees = Random.range(0.0, 360.0) }
//            addCollider {  }
        }
        println("enemy: $enemy, components: ${enemy.componentBits}")
//        println("families: ${world.families}")
    }
}