package de.ppproductions.game

import de.ppproductions.codegen.Generated
import de.ppproductions.engine.app.AppWindow
import de.ppproductions.engine.app.GameLoop
import de.ppproductions.engine.app.Uppercut
import de.ppproductions.engine.systems.*
import de.ppproductions.game.systems.SpawnEnemies
import javafx.application.Application
import javafx.stage.Stage
import tornadofx.*


class UppercutGame : App() {
    override val primaryView = AppWindow::class

    private val mainLoop: GameLoop = GameLoop(Uppercut.world)
    private val codegen = Generated


    override fun start(stage: Stage) {
        super.start(stage)
        initializeSystems()
        mainLoop.start()
    }

    fun initializeSystems() {
        with(Uppercut.world) {
            this += Uppercut.input
            this += UpdatePositions(this)
            this += UpdateColliders(this)
            this += CollisionDetection(this)
            this += DrawSprites(this, Uppercut.layers[0])
            this += DrawColliders(this, Uppercut.layers[1])
            this += DrawRotationIndication(this, Uppercut.layers[2])
            this += SpawnEnemies(this)
        }
    }
}

fun main(args: Array<String>) {
    Application.launch(UppercutGame::class.java, *args)
}