package game.systems.health

import ecs.Entity
import ecs.Initializer
import ecs.Pool
import ecs.systems.ExecuteSystem
import ecs.systems.RenderSystem
import game.PLAYER_ENTITY
import game.WORLD_BOUNDS
import game.components.Position
import game.components.Rotation
import game.components.Size
import game.components.Sprite
import generated.*

object DisplayPlayerHealth : RenderSystem(), Initializer {
    private val player = PLAYER_ENTITY

    lateinit var outLine: Entity
    lateinit var fill: Entity

    override fun initialize() {
        outLine = Pool.entity {
            sprite = Sprite("health-outline.png", 4)
            size = Size(222.0, 19.0)
            rotation = Rotation(0.0)
            position = Position(
                    x = WORLD_BOUNDS.width / 2,
                    y = 10.0 + size.height / 2)
        }
        fill = Pool.entity {
            sprite = Sprite("health-fill.png", 4)
            size = Size(220.0, 17.0)
            rotation = Rotation(0.0)
            position = Position(
                    x = WORLD_BOUNDS.width / 2,
                    y = 11.0 + size.height / 2)
        }
    }

    override fun render() {
        val health = player.health
        var percentage = 0.0
        if (health.value > 0)
            percentage =  health.value.toDouble() / health.maxValue.toDouble()

        fill.size = fill.size.copy(width = 220.0 * percentage)
    }
}