package game

import ecs.Entity
import ecs.Pool
import ecs.Systems
import ecs.fromPrefab
import game.prefabs.PlayerShip
import game.systems.creation.SpawnEnemies
import game.systems.destruction.DestroyDeadEnemies
import game.systems.destruction.DestroyOffScreenEntities
import game.systems.general.CollisionDetection
import game.systems.general.Input
import game.systems.general.MovementSystem
import game.systems.general.RenderSystem
import game.systems.health.ApplyDamageWhenHit
import game.systems.health.DisplayPlayerHealth
import game.systems.health.SubtractHealthWhenReceivedDamage
import game.systems.player.ControlSystem
import game.systems.shooting.HandleCooldowns
import game.systems.shooting.ShootingSystem
import game.systems.shooting.TargetAndShootAtPlayer
import game.util.Settings
import game.util.Time
import javafx.application.Application
import javafx.geometry.BoundingBox
import javafx.geometry.Bounds
import javafx.scene.control.Label
import javafx.scene.layout.StackPane
import tornadofx.*
import java.lang.System.currentTimeMillis
import kotlin.concurrent.timer

const val APP_VERSION = 0.1

val PLAYER_ENTITY: Entity = Pool.entity fromPrefab PlayerShip


class UppercutApp : App() {
    override val primaryView = MainView::class
}

class MainView : View("Project Uppercut v$APP_VERSION") {
    lateinit var screen: StackPane
    lateinit var fpsText: Label
    lateinit var entityText: Label

    private val bounds: Bounds = BoundingBox(0.0, 0.0, 800.0, 600.0)

    override val root = borderpane {
        prefWidth = bounds.width
        prefHeight = bounds.height + 20.0
        top = hbox {
            fpsText = label()
            spacer {  }
            entityText = label()
            spacer {  }
            checkbox("Draw Bounds", Settings.debugDraw) {
                isFocusTraversable = false
            }
        }
        screen = StackPane()
        center = screen
    }

    init {
        initializeSytems()

        val renderer = RenderSystem(screen, bounds)
        runGameLoop(renderer)
    }

    private fun initializeSytems() {

        Input.pane = screen
        Systems += Input
        Systems += MovementSystem(bounds)
        Systems += ControlSystem(bounds)
        Systems += DestroyOffScreenEntities
        Systems += DestroyDeadEnemies
        Systems += ApplyDamageWhenHit
        Systems += SubtractHealthWhenReceivedDamage
        Systems += SpawnEnemies(bounds)
        Systems += TargetAndShootAtPlayer
        Systems += ShootingSystem
        Systems += HandleCooldowns
        Systems += CollisionDetection
        Systems += DisplayPlayerHealth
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
                updateUI()
                if (!screen.isFocused)
                    screen.requestFocus()
            }
        }
    }

    private fun updateUI() {
        fpsText.text = "FPS: ${"%.0f".format(Time.framesPerSecond)}"
        entityText.text = "Entities: ${Pool.entities.size}"
    }
}

fun main(args: Array<String>) {
    Application.launch(UppercutApp::class.java, *args)
    System.exit(0)
}
