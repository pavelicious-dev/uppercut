package game.systems.creation

import ecs.Pool
import ecs.fromPrefab
import ecs.systems.TimedSystem
import game.WORLD_BOUNDS
import game.components.Position
import game.components.Velocity
import game.prefabs.EnemyShip
import game.util.Random
import generated.position
import generated.velocity

object SpawnEnemies : TimedSystem() {
    override val period: Long
        get() = 3000L

    override fun tick() {
        val enemy = Pool.entity fromPrefab EnemyShip
        with(enemy) {
            position = Position(
                    x = Random.range(WORLD_BOUNDS.minX, WORLD_BOUNDS.maxX),
                    y = Random.range(WORLD_BOUNDS.minY, WORLD_BOUNDS.maxY))

            velocity = Velocity(
                    horizontal = Random.range(-50.0, 50.0),
                    vertical = Random.range(-50.0, 50.0)
            )
        }
    }
}