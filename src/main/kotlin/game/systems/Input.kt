package game.systems

import ecs.Event
import ecs.InitializeSystem
import game.components.Position
import javafx.event.EventHandler
import javafx.scene.ImageCursor
import javafx.scene.image.Image
import javafx.scene.input.KeyCode
import javafx.scene.layout.Pane

sealed class MouseArguments : Event.Arguments
object MouseClicked : MouseArguments()

object Input : InitializeSystem {
    lateinit var pane: Pane

    private val keysPressed = BooleanArray(255)
    private var mousePos = Position()

    val onMouseClicked: Event<MouseClicked> = Event()
    val mousePosition: Position
        get() = mousePos

    fun isKeyDown(keyCode: KeyCode) = keysPressed[keyCode.ordinal]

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
        pane.cursor = ImageCursor(Image("crosshair.png"), 24.0, 23.0)
        pane.onMouseMoved = EventHandler { mousePos = Position(it.x, it.y) }
        pane.onMouseClicked = EventHandler { onMouseClicked.dispatch(this, MouseClicked) }
        pane.onKeyPressed = EventHandler { keysPressed[it.code.ordinal] = true }
        pane.onKeyReleased = EventHandler { keysPressed[it.code.ordinal] = false }
    }
}