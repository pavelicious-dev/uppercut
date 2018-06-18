package game.systems.health

import ecs.Entity
import ecs.ExecuteSystem
import ecs.InitializeSystem
import ecs.Pool
import game.components.Player
import game.components.Position
import game.components.Size
import game.components.Sprite
import generated.*

object DisplayPlayerHealth : InitializeSystem, ExecuteSystem {
    private val player by lazy { Pool.family(Player::class).single() }

    lateinit var outLine: Entity
    lateinit var fill: Entity

    override fun initialize() {
        outLine = Pool.entity {
            sprite = Sprite("health-outline.png", 4)
            size = Size(222.0, 39.0)
            position = Position(10.0, 10.0)
            addRotation {  }
        }
        fill = Pool.entity {
            sprite = Sprite("health-fill.png", 4)
            size = Size(34.0, 37.0)
            position = Position(11.0, 11.0)
            addRotation {  }
        }
    }

    override fun execute(deltaTime: Double) {
        val health = player.health
        var percentage = 0.0
        if (health.value > 0)
            percentage =  health.value.toDouble() / health.maxValue.toDouble()

        fill.size = fill.size.copy(width = 220.0 * percentage)
    }
}