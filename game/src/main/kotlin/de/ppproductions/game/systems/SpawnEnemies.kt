package de.ppproductions.game.systems

import de.ppproductions.ecs.TimedSystem
import de.ppproductions.ecs.World
import de.ppproductions.engine.components.*
import de.ppproductions.engine.util.Random
import de.ppproductions.engine.util.Settings
import de.ppproductions.engine.util.geometry.Rectangle
import de.ppproductions.engine.util.geometry.Vector2

class SpawnEnemies(world: World) : TimedSystem(world) {
    override val period: Double
        get() = 3.0

    override fun tick() {
        val pos = Vector2(
                x = Random.range(0.0, Settings.SCREEN_BOUNDS.width),
                y = Random.range(0.0, Settings.SCREEN_BOUNDS.height))

        val size = Vector2(42.0, 46.5)

        world.entity {
            +Position(pos.x, pos.y)
            +Velocity(Random.range(-10.0, 10.0), Random.range(-10.0, 10.0))
            +Sprite("enemy-ship.png")
            +Size(size.x, size.y)
            +Rotation( Random.range(0.0, 360.0) )
            +Collider(Rectangle(pos, size).toPolygon())
        }
    }
}