package de.ppproductions.game

import de.ppproductions.codegen.GameWorld
import de.ppproductions.ecs.World
import de.ppproductions.engine.app.AppWindow
import de.ppproductions.engine.app.GameLoop
import de.ppproductions.engine.systems.*
import de.ppproductions.engine.util.Settings
import de.ppproductions.game.systems.SpawnEnemies
import javafx.application.Application
import javafx.geometry.Insets
import javafx.scene.Scene
import javafx.scene.canvas.Canvas
import javafx.scene.layout.Background
import javafx.scene.layout.BackgroundFill
import javafx.scene.layout.CornerRadii
import javafx.scene.layout.StackPane
import javafx.scene.paint.Color
import javafx.stage.Stage
import tornadofx.*


class UppercutGame : App() {
    private val world = GameWorld()
    private val mainLoop = GameLoop(world)
    private val layers: Array<Canvas> = Array(10) { Canvas(Settings.SCREEN_BOUNDS.x, Settings.SCREEN_BOUNDS.y) }
    private val screen: StackPane = StackPane(*layers).also {
        it.background = Background(BackgroundFill(Color.WHITE, CornerRadii.EMPTY, Insets.EMPTY))
    }
    val window = AppWindow(world, screen)


    override fun start(stage: Stage) {
        with(stage) {
            scene = Scene(window.root)
            title = window.title
            show()
        }
        initializeSystems()
        mainLoop.start()
    }

    fun initializeSystems() {
        with(world) {
            this += KeyboardAndMouseInput(world, screen.parent)
            this += ApplyMovement(this)
            this += UpdateColliders(this)
            this += CollisionDetection(this)
            this += DrawSprites(this, layers[0])
            this += DrawColliders(this, layers[1])
            this += DrawRotationIndication(this, layers[2])
            this += SpawnEnemies(this)
        }
    }
}

fun main(args: Array<String>) {
    Application.launch(UppercutGame::class.java, *args)
}