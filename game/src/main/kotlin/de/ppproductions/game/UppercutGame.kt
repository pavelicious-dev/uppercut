package de.ppproductions.game

import de.ppproductions.codegen.Generated
import de.ppproductions.engine.app.AppWindow
import de.ppproductions.engine.app.GameLoop
import de.ppproductions.engine.app.Uppercut
import de.ppproductions.engine.systems.CollisionSystem
import de.ppproductions.engine.systems.MovementSystem
import de.ppproductions.engine.systems.RenderEntitiesSystem
import de.ppproductions.game.systems.SpawnEnemySystem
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
            addSystem(Uppercut.input)
            addSystem(CollisionSystem(this))
            addSystem(MovementSystem(this))
            addSystem(RenderEntitiesSystem(this, Uppercut.screen))
            addSystem(SpawnEnemySystem(this))
        }
    }
}

fun main(args: Array<String>) {
    Application.launch(UppercutGame::class.java, *args)
}