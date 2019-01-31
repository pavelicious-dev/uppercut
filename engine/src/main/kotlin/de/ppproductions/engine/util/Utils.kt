package de.ppproductions.engine.util

import de.ppproductions.engine.util.geometry.Polygon
import javafx.scene.canvas.GraphicsContext
import java.net.URL


object Utils {
    fun loadResource(fileName: String): URL {
        return Utils::class.java.classLoader.getResource(fileName)
    }


    fun GraphicsContext.drawPolygon(polygon: Polygon, fill: Boolean = false) {
        val xCoords = polygon.points.map { it.x }.toDoubleArray()
        val yCoords = polygon.points.map { it.y }.toDoubleArray()
        val points = polygon.points.size

        if (fill) fillPolygon(xCoords, yCoords, points) else strokePolygon(xCoords, yCoords, points)
    }
}







