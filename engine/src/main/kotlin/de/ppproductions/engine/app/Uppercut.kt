package de.ppproductions.engine.app

import de.ppproductions.ecs.World
import de.ppproductions.engine.systems.KeyboardAndMouseInput
import de.ppproductions.engine.util.Settings
import javafx.geometry.Insets
import javafx.scene.canvas.Canvas
import javafx.scene.layout.*
import javafx.scene.paint.Color

object Uppercut {
    const val VERSION = 0.1

    val world: World = World()

    val layers: Array<Canvas> = Array(10) { Canvas(Settings.SCREEN_BOUNDS.width, Settings.SCREEN_BOUNDS.height) }
    val screen: StackPane = StackPane(*layers).also {
        it.background = Background(BackgroundFill(Color.WHITE, CornerRadii.EMPTY, Insets.EMPTY))
    }

    val input: KeyboardAndMouseInput by lazy { KeyboardAndMouseInput(world, screen.parent) }
}