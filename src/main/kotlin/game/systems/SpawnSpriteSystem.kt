package game.systems

import ecs.Pool
import ecs.TimedSystem
import game.components.*
import game.util.Random
import javafx.geometry.Bounds

class SpawnSpriteSystem(val bounds: Bounds) : TimedSystem(200L) {
    override fun tick() {
        val hex = Pool.entity {
            add<Sprite> {fileName = "hexagon.png" }
            add<Position> {
                x = Random.range(bounds.minX, bounds.maxX)
                y = Random.range(bounds.minY, bounds.maxY)
            }
            add<Size> {
                width = 32.0
                height = 37.0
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