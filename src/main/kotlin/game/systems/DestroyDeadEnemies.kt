package game.systems

import ecs.*
import game.components.Enemy
import game.components.Health
import generated.health

object DestroyDeadEnemies : ReactiveSystem, CleanupSystem {
    override val entities: List<Entity>
        get() = Pool.family(Enemy::class, Health::class)

    override fun cleanup() {
        for (entity in entities) {

            entity.health.onDamageReceived += { source, args ->
                run {
                    println("$source received damage")
                }
            }

            entity.health.onDeath += { source, _ ->
                run {
                    val enemy = source as Entity
                    println("$enemy is dead")
                    enemy.destroy()

                }
            }
        }
    }
}