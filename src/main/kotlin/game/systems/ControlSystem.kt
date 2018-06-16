package game.systems

import ecs.ExecuteSystem
import ecs.Pool
import ecs.ofFamily
import game.components.*
import game.families.Renderable
import game.util.Utils
import generated.*
import javafx.event.EventHandler
import javafx.geometry.Bounds
import javafx.scene.ImageCursor
import javafx.scene.image.Image
import javafx.scene.input.KeyCode
import javafx.scene.layout.Pane

class ControlSystem(private val pane: Pane, private val bounds: Bounds) : ExecuteSystem {

    private val controllable = Pool.entity ofFamily Renderable

    // TODO refactor into component
    private val playerSpeed = 100.0
    private var horizontalVelocity = 0.0
    private var verticalVelocity = 0.0

    private var mousePosition = Position()

    init {
        initializePlayer()
        initializeInputEvents()
    }

    private fun initializeInputEvents() {
        pane.cursor = ImageCursor(Image("crosshair.png"), 24.0, 23.0)
        pane.onMouseMoved = EventHandler {
            mousePosition.x = it.x
            mousePosition.y = it.y
        }
        pane.onMouseClicked = EventHandler {
            if (controllable.shooter.canShoot)
                controllable.isShooting = true
        }
        pane.onKeyPressed = EventHandler {
            when (it.code) {
                KeyCode.A -> horizontalVelocity = -playerSpeed
                KeyCode.D -> horizontalVelocity = playerSpeed
                KeyCode.W -> verticalVelocity = -playerSpeed
                KeyCode.S -> verticalVelocity = playerSpeed
                else -> it.consume()
            }
        }
        pane.onKeyReleased = EventHandler {
            when (it.code) {
                KeyCode.A, KeyCode.D -> horizontalVelocity = 0.0
                KeyCode.W, KeyCode.S -> verticalVelocity = 0.0
                else -> it.consume()
            }
        }
    }

    private fun initializePlayer() {
        with(controllable) {
            name = "PLAYER"
            isPlayer = true
            addVelocity {  }
            addShooter { cooldown = 100L }

            with(sprite) {
                fileName = "player-ship.png"
                layer = 2
            }
            with(size) {
                width = 56.0
                height = 38.0
            }
            addCollider {  }

            with(position) {
                val size = controllable.get<Size>()
                x = bounds.width / 2.0 - size.width / 2.0
                y = bounds.height / 2.0 - size.height / 2.0
            }
        }
    }

    override fun execute(deltaTime: Double) {
        with(controllable.shooter) {
            target = mousePosition
        }
        with(controllable.velocity) {
            horizontal = horizontalVelocity
            vertical = verticalVelocity
        }
        with(controllable.rotation) {
            val position = controllable.position
            degrees = Utils.angleBetween(position, mousePosition)
        }
    }
}