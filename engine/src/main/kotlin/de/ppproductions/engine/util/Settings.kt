package de.ppproductions.engine.util

import de.ppproductions.engine.util.geometry.Vector2
import javafx.beans.property.Property
import javafx.beans.property.SimpleBooleanProperty

object Settings {
    const val VERSION = 0.1
    const val EPSILON = 1.0e-7

    const val MAX_ENTITIES = 2048
    const val MAX_COMPONENTS = 1024

    val SCREEN_BOUNDS = Vector2(800.0, 600.0)

    var debugDraw: Property<Boolean> = SimpleBooleanProperty(true)
}
