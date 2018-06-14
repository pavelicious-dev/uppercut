package game.systems

import ecs.Pool
import ecs.TimedSystem
import game.components.*
import game.util.Random
import javafx.geometry.Bounds

class SpawnSpriteSystem(val bounds: Bounds) : TimedSystem(2000L) {
    override fun tick() {
        val hex = Pool.entity {
            add<Sprite> {fileName = "enemy-ship.png" }
            add<Position> {
                x = Random.range(bounds.minX, bounds.maxX)
                y = Random.range(bounds.minY, bounds.maxY)
            }
            add<Size> {
                width = 46.0
                height = 42.0
            }
            add<Velocity> {
                horizontal = Random.range(-50.0, 50.0)
                vertical = Random.range(-50.0, 50.0)
            }
            add<Rotation> { degrees = Random.range(0.0, 359.9) }
        }
        println("Entity spawned: $hex")
    }
}