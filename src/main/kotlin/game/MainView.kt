package game

import ecs.Pool
import ecs.Systems
import game.components.Position
import game.components.Sprite
import game.systems.RenderSystem
import javafx.application.Application
import javafx.scene.canvas.Canvas
import tornadofx.*
import java.util.*
import kotlin.concurrent.timer

const val APP_VERSION = 0.1

class UppercutApp : App() {
    override val primaryView = MainView::class
}

class MainView : View("Project Uppercut v$APP_VERSION") {
    lateinit var mainCanvas: Canvas

    override val root = gridpane {
        mainCanvas = canvas {
            width = 800.0
            height = 600.0
        }
    }

    init {

        Systems += RenderSystem(mainCanvas)


        val rng = Random()
        val w = mainCanvas.width
        val h = mainCanvas.height


        for (i in 0 until 1000) {
            Pool.entity {
                add<Sprite> { fileName = "hexagon.png" }
                add<Position> {
                    x = rng.nextDouble() * w
                    y = rng.nextDouble() * h
                }
            }
        }

        var currentTime = java.lang.System.currentTimeMillis()
        timer(period = 1000 / 30) {
            val newTime = scheduledExecutionTime()
            val frameTime = newTime - currentTime
            currentTime = newTime

            Systems.update(frameTime * 0.001f)
        }


    }
}

fun main(args: Array<String>) {
    Application.launch(UppercutApp::class.java, *args)
}
