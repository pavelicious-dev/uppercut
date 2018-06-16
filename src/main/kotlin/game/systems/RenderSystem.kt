package game.systems

import ecs.Entity
import ecs.ExecuteSystem
import ecs.Pool
import ecs.ReactiveSystem
import game.components.Position
import game.components.Rotation
import game.components.Size
import game.components.Sprite
import game.families.Renderable
import game.util.Settings
import generated.hasCollision
import generated.isEnemy
import generated.isPlayer
import javafx.geometry.Bounds
import javafx.scene.canvas.Canvas
import javafx.scene.image.Image
import javafx.scene.layout.StackPane
import javafx.scene.paint.Color
import tornadofx.*

class RenderSystem(screen: StackPane, val bounds: Bounds) : ExecuteSystem, ReactiveSystem {
    private val cachedImages: HashMap<String, Image> = hashMapOf()
    private val layers: Array<Canvas> = Array(5, { Canvas(bounds.width, bounds.height) })

    init {
        screen.children.addAll(layers)
    }

    override val entities: List<Entity>
        get() = Pool.family(Renderable)

    override fun execute(deltaTime: Double) {
        for (layer in layers) {
            val graphics = layer.graphicsContext2D
            graphics.clearRect(0.0, 0.0, layer.width, layer.height)
        }

        val topLayer = layers.last().graphicsContext2D
        topLayer.stroke = Color.BLACK
        topLayer.strokeRect(0.0, 0.0, bounds.width, bounds.height)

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
                graphics.stroke = if (entity.isEnemy) Color.RED else Color.GREEN
                graphics.strokeRect(position.x, position.y, size.width, size.height)
            }
        }
    }
}