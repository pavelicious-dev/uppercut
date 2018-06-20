package game.systems.player

import ecs.EventListener
import ecs.Initializer
import ecs.Systems
import ecs.systems.ExecuteSystem
import game.PLAYER_ENTITY
import game.components.*
import game.components.Target
import game.systems.general.Input
import game.util.angleBetween
import generated.*
import javafx.geometry.Bounds
import javafx.scene.input.KeyCode

class ControlSystem(private val bounds: Bounds) : ExecuteSystem(), Initializer {

    private val player = PLAYER_ENTITY

    override fun initialize() {
        initializePlayer()
        initializeEvents()
    }

    private fun initializePlayer() {
        with(player) {
            position = Position(
                    x = bounds.width / 2.0 - size.width / 2.0,
                    y = bounds.height / 2.0 - size.height / 2.0
            )
        }
    }

    private fun initializeEvents() {
        Input.onMouseClicked += EventListener {
            if (!player.hasCooldown)
                Shooter.onShotFired.dispatch(ShotFired(player))
        }

        Input.onKeyPressed += EventListener(
                filter = {args -> args.key == KeyCode.SPACE}) {
            Systems.stopAllSystems = !Systems.stopAllSystems
        }
    }

    override fun execute(deltaTime: Double) {
        val speed = player.speed.unitsPerSecond
        val horizontal = Input.horizontal * speed
        val vertical = Input.vertical * speed

        with(player) {
            target = Target(Input.mousePosition)
            velocity = Velocity(horizontal, vertical)
            rotation.degrees = angleBetween(position, Input.mousePosition)
        }
    }
}