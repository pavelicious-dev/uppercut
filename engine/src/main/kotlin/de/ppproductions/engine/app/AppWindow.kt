package de.ppproductions.engine.app

import de.ppproductions.ecs.World
import de.ppproductions.engine.util.Settings
import de.ppproductions.engine.util.Time
import javafx.scene.Parent
import javafx.scene.layout.StackPane
import tornadofx.*

class AppWindow(val world: World, val mainScreen: Parent) : View("Project Uppercut v${Settings.VERSION}") {
    val systems: SystemPanel = SystemPanel(world)
    val ui = borderpane {
        top = hbox {
            paddingAll = 5.0
            label("FPS: ")
            label(Time.framesPerSecond)
        }
        left = systems

    }

    override val root = StackPane(mainScreen, ui).also {
        it.prefWidth = Settings.SCREEN_BOUNDS.x
        it.prefHeight = Settings.SCREEN_BOUNDS.y
        it.requestFocus()
    }
}