package game.systems

import ecs.Pool
import ecs.TimedSystem
import game.util.Random
import generated.*
import javafx.geometry.Bounds

class SpawnEnemySystem(private val bounds: Bounds) : TimedSystem(2000L) {
    override fun tick() {
        Pool.entity {
            markAsEnemy()
            addShooter {  }
            addSprite {fileName = "enemy-ship.png" }
            addPosition {
                x = Random.range(bounds.minX, bounds.maxX)
                y = Random.range(bounds.minY, bounds.maxY)
            }
            addSize {
                width = 46.0
                height = 42.0
            }
            addVelocity {
                horizontal = Random.range(-50.0, 50.0)
                vertical = Random.range(-50.0, 50.0)
            }
            addRotation {  }
        }
    }
}