package game

import ecs.Entity
import ecs.Pool
import ecs.Systems
import game.systems.DestroyOffScreenEntitySystem
import game.systems.MovementSystem
import game.systems.RenderSystem
import game.systems.SpawnSpriteSystem
import game.util.Time
import javafx.application.Application
import javafx.geometry.BoundingBox
import javafx.geometry.Bounds
import javafx.scene.canvas.Canvas
import javafx.scene.control.Label
import tornadofx.*
import java.lang.System.currentTimeMillis
import kotlin.concurrent.timer

const val APP_VERSION = 0.1

class UppercutApp : App() {
    override val primaryView = MainView::class
}

class MainView : View("Project Uppercut v$APP_VERSION") {
    lateinit var mainCanvas: Canvas
    lateinit var fpsText: Label

    val bounds: Bounds = BoundingBox(0.0, 0.0, 800.0, 600.0)

    override val root = borderpane {
        top = hbox {
            fpsText = label()
        }
        mainCanvas = canvas {
            width = bounds.width
            height = bounds.height
        }
        center = mainCanvas
    }

    init {

        Entity.MAX_COMPONENTS = 8

        val renderer =  RenderSystem(mainCanvas)
        Systems += MovementSystem(bounds)
        Systems += DestroyOffScreenEntitySystem
        Systems += SpawnSpriteSystem(bounds)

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
                fpsText.text = "FPS: ${"%.1f".format(Time.framesPerSecond)}"
            }
        }
    }
}

fun main(args: Array<String>) {
    Application.launch(UppercutApp::class.java, *args)
    System.exit(0)
}
