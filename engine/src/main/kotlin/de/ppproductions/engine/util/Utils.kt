package de.ppproductions.engine.util

import de.ppproductions.engine.util.geometry.Polygon
import javafx.scene.canvas.GraphicsContext
import java.net.URL


object Utils {
    fun loadResource(fileName: String): URL {
        return Utils::class.java.classLoader.getResource(fileName)
    }


    fun GraphicsContext.drawPolygon(polygon: Polygon, fill: Boolean = false) {
        val xCoords = polygon.points.xCoordinates
        val yCoords = polygon.points.yCoordinates
        val points = polygon.points.size

        if (fill) fillPolygon(xCoords, yCoords, points) else strokePolygon(xCoords, yCoords, points)
    }
}







