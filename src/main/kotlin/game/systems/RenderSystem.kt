package game.systems

import ecs.*
import game.components.Position
import game.components.Rotation
import game.components.Size
import game.components.Sprite
import game.families.Renderable
import game.util.Settings
import javafx.geometry.Bounds
import javafx.scene.canvas.Canvas
import javafx.scene.image.Image
import javafx.scene.layout.Pane
import javafx.scene.paint.Color
import tornadofx.*

class RenderSystem(screen: Pane, bounds: Bounds) : ExecuteSystem, ReactiveSystem {
    private val cachedImages: HashMap<String, Image> = hashMapOf()
    private val layers: Array<Canvas> = Array(5, { Canvas(bounds.width, bounds.height) })

    init {
        for (layer in layers)
            screen.add(layer)
    }

    override val entities: List<Entity>
        get() = Pool.family(Renderable)

    override fun execute(deltaTime: Double) {
        for (layer in layers) {
            val graphics = layer.graphicsContext2D
            graphics.clearRect(0.0, 0.0, layer.width, layer.height)
        }

        for (entity in entities) {
            val sprite = entity.get<Sprite>()
            val position = entity.get<Position>()
            val size = entity.get<Size>()
            val rotation = entity.get<Rotation>()

            val image = cachedImages.getOrPut(sprite.fileName, { Image(sprite.fileName) })
            val graphics = layers[sprite.layer].graphicsContext2D

            graphics.save()
            graphics.translate(position.x + size.width / 2.0, position.y + size.height / 2.0)
            graphics.rotate(rotation.degrees)
            graphics.translate(-size.width / 2.0, -size.height / 2.0)
            graphics.drawImage(image, 0.0, 0.0, size.width, size.height)
            graphics.restore()

            if (Settings.debugDraw.value) {
                graphics.stroke = Color.RED
                graphics.strokeRect(position.x, position.y, size.width, size.height)
            }
        }
    }
}