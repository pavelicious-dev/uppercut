package de.ppproductions.engine.util

import javafx.beans.property.Property
import javafx.beans.property.SimpleBooleanProperty
import javafx.scene.shape.Rectangle

object Settings {
    const val MAX_ENTITIES = 2048
    const val MAX_COMPONENTS = 1024

    val SCREEN_BOUNDS: Rectangle = Rectangle(800.0, 600.0)

    var debugDraw: Property<Boolean> = SimpleBooleanProperty(true)
}
