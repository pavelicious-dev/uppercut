package de.ppproductions.engine.systems

import de.ppproductions.ecs.*
import de.ppproductions.engine.components.Position
import javafx.event.EventHandler
import javafx.scene.ImageCursor
import javafx.scene.image.Image
import javafx.scene.input.KeyCode
import javafx.scene.layout.Region
import java.util.*


class InputSystem(world: World, val region: Region) : Executer(world), Initializer {
    private val mouseEventQueue: Queue<Event.Arguments> = ArrayDeque()
    private val keyEventQueue: Queue<Event.Arguments> = ArrayDeque()

    private val keysPressed = BooleanArray(255)
    private var mousePos = Position()
    val mousePosition: Position
        get() = mousePos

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

        region.onMouseMoved = EventHandler {
            val newPos = Position(it.x, it.y)
            mouseEventQueue.offer(MouseMoved(mousePos, newPos))
            mousePos = newPos
        }
        region.onMouseClicked = EventHandler {
            mouseEventQueue.offer(MouseClicked(Position(it.x, it.y)))
//            events publish MouseClicked
        }
        region.onKeyPressed = EventHandler {
            keysPressed[it.code.ordinal] = true
            keyEventQueue.offer(KeyPressed(it.code))
//            events publish KeyPressed(it.code)
        }
        region.onKeyReleased = EventHandler {
            keysPressed[it.code.ordinal] = false
            keyEventQueue.offer(KeyReleased(it.code))
//            events publish KeyReleased(it.code)
        }
    }

    override fun execute(deltaTime: Double) {
        while (mouseEventQueue.isNotEmpty())
            world.events publish mouseEventQueue.poll()

        while (keyEventQueue.isNotEmpty())
            world.events publish keyEventQueue.poll()
    }

    fun isKeyDown(keyCode: KeyCode) = keysPressed[keyCode.ordinal]
}


data class MouseClicked(val pos: Position) : Event.Arguments
data class MouseMoved(val from: Position, val to: Position) : Event.Arguments

data class KeyPressed(val key: KeyCode) : Event.Arguments
data class KeyReleased(val key: KeyCode) : Event.Arguments