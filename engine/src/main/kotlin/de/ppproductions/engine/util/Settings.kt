package de.ppproductions.engine.util

import javafx.beans.property.Property
import javafx.beans.property.SimpleBooleanProperty
import javafx.geometry.Rectangle2D

object Settings {
    const val EPSILON = 1.0e-7

    const val MAX_ENTITIES = 2048
    const val MAX_COMPONENTS = 1024

    val SCREEN_BOUNDS = Rectangle2D(0.0, 0.0, 800.0, 600.0)

    var debugDraw: Property<Boolean> = SimpleBooleanProperty(true)
}
