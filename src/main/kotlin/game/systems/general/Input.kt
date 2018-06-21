package game.systems.general

import ecs.Event
import ecs.Initializer
import ecs.System
import game.components.Position
import javafx.event.EventHandler
import javafx.scene.ImageCursor
import javafx.scene.image.Image
import javafx.scene.input.KeyCode
import javafx.scene.layout.Region

object MouseClicked : Event.Arguments

data class KeyArguments(val key: KeyCode) : Event.Arguments

object Input : System, Initializer {
    lateinit var region: Region

    private val keysPressed = BooleanArray(255)
    private var mousePos = Position()

    val onMouseClicked: Event<MouseClicked> = Event()
    val mousePosition: Position
        get() = mousePos

    fun isKeyDown(keyCode: KeyCode) = keysPressed[keyCode.ordinal]

    val onKeyPressed: Event<KeyArguments> = Event()
    val onKeyReleased: Event<KeyArguments> = Event()

    val horizontal: Int
        get() {
            val left = if (isKeyDown(KeyCode.A) || isKeyDown(KeyCode.LEFT)) -1 else 0
            val right = if (isKeyDown(KeyCode.D) || isKeyDown(KeyCode.RIGHT)) 1 else 0
            return left + right
        }

    val vertical: Int
        get() {
            val up = if (isKeyDown(KeyCode.W) || isKeyDown(KeyCode.UP)) -1 else 0
            val down = if (isKeyDown(KeyCode.S) || isKeyDown(KeyCode.DOWN)) 1 else 0
            return up + down
        }

    override fun initialize() {
        region.cursor = ImageCursor(Image("crosshair.png"), 24.0, 23.0)
        region.onMouseMoved = EventHandler { mousePos = Position(it.x, it.y) }
        region.onMouseClicked = EventHandler { onMouseClicked.dispatch(MouseClicked) }
        region.onKeyPressed = EventHandler {
            keysPressed[it.code.ordinal] = true
            onKeyPressed.dispatch(KeyArguments(it.code))
        }
        region.onKeyReleased = EventHandler {
            keysPressed[it.code.ordinal] = false
            onKeyReleased.dispatch(KeyArguments(it.code))
        }
    }
}