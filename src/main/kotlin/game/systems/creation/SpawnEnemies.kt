package game.systems.creation

import ecs.Pool
import ecs.fromPrefab
import ecs.systems.TimedSystem
import game.components.Position
import game.components.Velocity
import game.prefabs.EnemyShip
import game.util.Random
import generated.position
import generated.velocity
import javafx.geometry.Bounds

class SpawnEnemies(private val bounds: Bounds) : TimedSystem() {
    override val period: Long
        get() = 3000L

    override fun tick() {
        val enemy = Pool.entity fromPrefab EnemyShip
        with(enemy) {
            position = Position(
                    x = Random.range(bounds.minX, bounds.maxX),
                    y = Random.range(bounds.minY, bounds.maxY))

            velocity = Velocity(
                    horizontal = Random.range(-50.0, 50.0),
                    vertical = Random.range(-50.0, 50.0)
            )
        }
    }
}