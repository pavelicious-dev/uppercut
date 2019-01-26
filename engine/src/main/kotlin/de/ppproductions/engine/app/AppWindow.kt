package de.ppproductions.engine.app

import de.ppproductions.engine.util.Settings
import de.ppproductions.engine.util.Time
import javafx.scene.layout.StackPane
import tornadofx.*

class AppWindow : View("Project Uppercut v${Uppercut.VERSION}") {
    val systems: SystemsWindow by inject()
    val ui = borderpane {
        top = hbox {
            paddingAll = 5.0
            label("FPS: ")
            label(Time.framesPerSecond)
        }
        left = systems.root
    }

    override val root = StackPane(Uppercut.screen, ui).also {
        it.prefWidth = Settings.SCREEN_BOUNDS.width
        it.prefHeight = Settings.SCREEN_BOUNDS.height
    }
}