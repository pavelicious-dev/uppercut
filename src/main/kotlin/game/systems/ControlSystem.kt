package game.systems

import ecs.ExecuteSystem
import ecs.Pool
import ecs.ofFamily
import game.components.*
import game.families.Renderable
import game.util.Utils
import javafx.event.EventHandler
import javafx.geometry.Bounds
import javafx.scene.ImageCursor
import javafx.scene.image.Image
import javafx.scene.input.KeyCode
import javafx.scene.layout.Pane

class ControlSystem(val pane: Pane, val bounds: Bounds) : ExecuteSystem {

    val player = Pool.entity ofFamily Renderable

    // TODO refactor into component
    val playerSpeed = 100.0
    var horizontalVelocity = 0.0
    var verticalVelocity = 0.0

    var mousePosition = Position()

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
            println("Mouse clicked")
            if (player.get<Shooter>().canShoot)
                player.add<Shot> {}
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
        player.add<Player> {}
        player.add<Velocity> {}
        player.add<Shooter> {}

        with(player.get<Sprite>()) {
            fileName = "player-ship.png"
            layer = 2
        }
        with(player.get<Size>()) {
            width = 56.0
            height = 38.0
        }
        with(player.get<Position>()) {
            val size = player.get<Size>()
            x = bounds.width / 2.0 - size.width / 2.0
            y = bounds.height / 2.0 - size.height / 2.0
        }
    }

    override fun execute(deltaTime: Double) {
        with(player.get<Shooter>()) {
            target = mousePosition
        }
        with(player.get<Velocity>()) {
            horizontal = horizontalVelocity
            vertical = verticalVelocity
        }
        with(player.get<Rotation>()) {
            val position = player.get<Position>()
            degrees = Utils.angleBetween(position, mousePosition)
        }
    }
}