package game.util

import game.components.Position
import game.components.Size
import game.level.Tile
import game.level.Level
import javafx.geometry.Point2D
import javafx.scene.image.Image
import javafx.scene.shape.Path
import javafx.scene.shape.Shape
import java.net.URL
import kotlin.math.atan2


object Utils


fun angleBetween(from: Position, to: Position): Double {
    val distance = Position(to.x - from.x, to.y - from.y)
    val radians = atan2(distance.y, distance.x)
    var degrees = Math.toDegrees(radians) + 90.0
    if (degrees < 0.0)
        degrees = 360.0 - (-degrees)

    return degrees
}


fun normalizedDirection(from: Position, to: Position): Point2D {
    val direction = Point2D(to.x - from.x, to.y - from.y)
    return direction.normalize()
}


fun center(pos: Position, size: Size): Position {
    return Position(pos.x + size.width / 2, pos.y + size.height / 2)
}


fun Shape.collidesWith(other: Shape): Boolean {
    val path = Shape.intersect(this, other) as Path
    return path.elements.size > 0
}


fun analyzeImage(img: Image): Level {
    val level = Level(img.width.toInt(), img.height.toInt())
    for (x in 0 until img.width.toInt()) {
        for (y in 0 until img.height.toInt()) {
            val color = img.pixelReader.getColor(x, y)
            level.addCell(Tile.parse(color))
        }
    }
    return level
}

fun loadResource(fileName: String): URL {
    return Utils::class.java.classLoader.getResource(fileName)
}

private val cachedImages: HashMap<String, Image> = hashMapOf()

fun loadImage(fileName: String, size: Size): Image {
    return cachedImages.getOrPut(fileName, {
        Image(fileName, size.width, size.height, true, true)
    })
}
