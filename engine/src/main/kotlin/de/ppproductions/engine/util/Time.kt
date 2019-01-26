package de.ppproductions.engine.util

import javafx.beans.property.DoubleProperty
import javafx.beans.property.IntegerProperty
import javafx.beans.property.SimpleDoubleProperty
import javafx.beans.property.SimpleIntegerProperty

object Time {
    const val TIME_STEP: Double = 0.0166

    val deltaTime: DoubleProperty = SimpleDoubleProperty(0.016)
    val framesPerSecond: IntegerProperty = SimpleIntegerProperty(0)
}