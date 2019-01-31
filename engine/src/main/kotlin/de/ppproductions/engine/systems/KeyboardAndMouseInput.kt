package de.ppproductions.engine.systems

import de.ppproductions.ecs.Event
import de.ppproductions.ecs.Executer
import de.ppproductions.ecs.Initializer
import de.ppproductions.ecs.World
import de.ppproductions.engine.util.geometry.Vector2
import javafx.application.Platform
import javafx.event.EventHandler
import javafx.scene.Parent
import javafx.scene.input.KeyCode
import java.util.*


class KeyboardAndMouseInput(world: World, private val region: Parent) : Executer(world), Initializer {
    private val mouseEventQueue: Queue<Event.Arguments> = ArrayDeque()
    private val keyEventQueue: Queue<Event.Arguments> = ArrayDeque()

    private val keysPressed = BooleanArray(255)
    private var mousePos: Vector2 = Vector2.zero
    val mousePosition: Vector2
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
        region.onMouseMoved = EventHandler {
            val newPos = Vector2(it.x, it.y)
            mouseEventQueue.offer(MouseMoved(mousePos, newPos))
            mousePos = newPos
        }
        region.onMouseClicked = EventHandler {
            mouseEventQueue.offer(MouseClicked(mousePos))
        }
        region.onKeyPressed = EventHandler {
            keysPressed[it.code.ordinal] = true
            keyEventQueue.offer(KeyPressed(it.code))
        }
        region.onKeyReleased = EventHandler {
            keysPressed[it.code.ordinal] = false
            keyEventQueue.offer(KeyReleased(it.code))
        }
    }

    override fun execute(deltaTime: Double) {
        Platform.runLater { region.requestFocus() }

        while (mouseEventQueue.isNotEmpty())
            world.events publish mouseEventQueue.poll()

        while (keyEventQueue.isNotEmpty())
            world.events publish keyEventQueue.poll()
    }

    fun isKeyDown(keyCode: KeyCode) = keysPressed[keyCode.ordinal]
}


data class MouseClicked(val pos: Vector2) : Event.Arguments
data class MouseMoved(val from: Vector2, val to: Vector2) : Event.Arguments

data class KeyPressed(val key: KeyCode) : Event.Arguments
data class KeyReleased(val key: KeyCode) : Event.Arguments