package de.ppproductions.game.systems

import de.ppproductions.ecs.TimedSystem
import de.ppproductions.ecs.World
import de.ppproductions.engine.*
import de.ppproductions.engine.util.Random
import de.ppproductions.engine.util.Settings
import de.ppproductions.engine.util.geometry.Rectangle
import de.ppproductions.engine.util.geometry.Vector2

class SpawnEnemies(world: World) : TimedSystem(world) {
    override val period: Double get() = 3.0

    val size = Size(84.0, 93.0)
    val sprite = Sprite("enemy-ship.png", size)

    override fun tick() {
        val pos = Vector2(
                x = Random.range(0.0, Settings.SCREEN_BOUNDS.x),
                y = Random.range(0.0, Settings.SCREEN_BOUNDS.y))

        world.entity {
            +Transform(
                    position = pos,
                    rotation = Random.range(0.0, 360.0),
                    scale = Random.range(0.25, 1.0))

            +Movement(
                    speed = Random.range(0.5, 2.0),
                    velocity = Velocity(Random.range(-10.0, 10.0), Random.range(-10.0, 10.0)))

            +sprite
            +Collider(Rectangle(pos, size).toPolygon())
        }
    }
}