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
import game.systems.general.RenderEntities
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
import javafx.event.EventHandler
import javafx.geometry.BoundingBox
import javafx.geometry.Bounds
import javafx.scene.control.CheckBox
import javafx.scene.control.Label
import javafx.scene.layout.Pane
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
    lateinit var systemsWindow: Pane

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

        systemsWindow = vbox {
            prefWidth = 150.0
            spacing = 2.0
            label("Systems running")
        }
        left = systemsWindow
    }

    init {
        initializeSystems()
        initializeSystemsWindow()

        runGameLoop()
    }

    private fun initializeSystems() {
        Input.pane = screen
        Systems += Input
        Systems += MovementSystem(bounds)
        Systems += ControlSystem(bounds)
        Systems += RenderEntities(screen, bounds)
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

    private fun initializeSystemsWindow() {
        val boxes = Systems.updateSystems.map {
            val box = CheckBox(it::class.simpleName)
            box.isSelected = true
            box.onAction = EventHandler { event ->
                it.isRunning = (event.source as CheckBox).isSelected
            }
            return@map box
        }
        systemsWindow.children.addAll(boxes)
    }

    private fun runGameLoop() {
        var currentTime = currentTimeMillis()
        timer(period = 16L) {
            val newTime = currentTimeMillis()
            val delta = (newTime - currentTime) * 0.001
            currentTime = newTime
            Time.deltaTime = delta

            runAsync {
                Systems.update(delta)
            } ui {
                Systems.render()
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
