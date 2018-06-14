package game

import ecs.Entity
import ecs.Systems
import game.systems.*
import game.util.Settings
import game.util.Time
import javafx.application.Application
import javafx.event.EventHandler
import javafx.geometry.BoundingBox
import javafx.geometry.Bounds
import javafx.scene.control.Label
import javafx.scene.layout.Pane
import tornadofx.*
import java.lang.System.currentTimeMillis
import kotlin.concurrent.timer

const val APP_VERSION = 0.1

class UppercutApp : App() {
    override val primaryView = MainView::class
}

class MainView : View("Project Uppercut v$APP_VERSION") {
    lateinit var screen: Pane
    lateinit var fpsText: Label

    val bounds: Bounds = BoundingBox(0.0, 0.0, 800.0, 600.0)

    override val root = borderpane {
        top = hbox {
            fpsText = label()
            spacer {  }
            checkbox("Draw Bounds", Settings.debugDraw) {
                isFocusTraversable = false
            }
        }
        screen = Pane()
        center = screen
    }

    init {
        Entity.MAX_COMPONENTS = 16

        initializeSytems()

        val renderer = RenderSystem(screen, bounds)
        runGameLoop(renderer)
    }

    private fun initializeSytems() {
        Systems += MovementSystem(bounds)
        Systems += ControlSystem(screen, bounds)
        Systems += DestroyOffScreenEntitySystem
        Systems += SpawnEnemySystem(bounds)
        Systems += TargetPlayerSystem
        Systems += ShootingSystem()
    }

    private fun runGameLoop(renderer: RenderSystem) {
        var currentTime = currentTimeMillis()
        timer(period = 16L) {
            val newTime = currentTimeMillis()
            val delta = (newTime - currentTime) * 0.001
            currentTime = newTime
            Time.deltaTime = delta

            runAsync {
                Systems.update(delta)
            } ui {
                renderer.execute(delta)
                fpsText.text = "FPS: ${"%.0f".format(Time.framesPerSecond)}"

                if (!screen.isFocused)
                    screen.requestFocus()
            }
        }
    }
}

fun main(args: Array<String>) {
    Application.launch(UppercutApp::class.java, *args)
    System.exit(0)
}
