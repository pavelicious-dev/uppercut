package game.systems.creation

import ecs.Pool
import ecs.TimedSystem
import game.components.Health
import game.util.Random
import generated.*
import javafx.geometry.BoundingBox
import javafx.geometry.Bounds

class SpawnEnemies(private val bounds: Bounds) : TimedSystem(1000L) {
    override fun tick() {
        Pool.entity {
            isEnemy = true

            health = Health(10)
            isDamagable = true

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
            addCollider {  }
            addVelocity {
                horizontal = Random.range(-50.0, 50.0)
                vertical = Random.range(-50.0, 50.0)
            }
            addRotation {  }
        }
    }
}