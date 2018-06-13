import ecs.*
import ecs.Component
import javafx.scene.Parent
import tornadofx.*
import tornadofx.Stylesheet.Companion.label
import java.util.*
import kotlin.concurrent.timer

val rng = Random()

object MovementSystem : IterateSystem {
    override val entities: Set<Entity>
        get() = Pool.family(Position::class, Velocity::class)

    override fun processEntity(entity: Entity, deltaTime: Float) {
        val position = entity.get<Position>()
        val velocity = entity.get<Velocity>()

        position.x += velocity.horizontal * deltaTime
        position.y += velocity.vertical * deltaTime
    }
}

object EnemySpawnSystem : TimedSystem(1000L) {
    override fun tick() {
        val enemy = Pool.entity ofFamily Dragon
        println("Enemy spawned: $enemy")
    }
}

object EnemyDestroySystem : TimedSystem(2000L), ReactiveSystem {
    override val entities: Set<Entity>
        get() = Pool.family(Monster)

    var iterations: Int = 5

    override fun tick() {
        if (iterations <= 0) {
            timer.cancel()
            Systems -= this
            return
        }

        if (entities.isNotEmpty()) {
            entities.first().let {
                println("Enemy destroyed: $it")
                it.destroy()
            }
            iterations--
        }
    }
}

data class Position(var x: Float = 0f, var y: Float = 0f) : Component
data class Velocity(var horizontal: Float = 0f, var vertical: Float = 0f) : Component
data class Health(var value: Int = 0, var maxValue: Int = 0) : Component
class Enemy : Component
data class FireBreath(var range: Int = 0) : Component

object Monster : Family(components = *arrayOf(Position::class, Velocity::class, Health::class, Enemy::class))
object Dragon : Family(base = Monster, components = *arrayOf(FireBreath::class))





fun main(args: Array<String>) {

    Entity.MAX_COMPONENTS = 8

    Systems += MovementSystem
    Systems += EnemyDestroySystem
    Systems += EnemySpawnSystem


    var currentTime = java.lang.System.currentTimeMillis()
    timer(period = 1000 / 60) {
        val newTime = scheduledExecutionTime()
        val frameTime = newTime - currentTime
        currentTime = newTime

        Systems.update(frameTime * 0.001f)
    }
}