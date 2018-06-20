package game.systems.general

import ecs.Entity
import ecs.Pool
import ecs.systems.EntityObserver
import ecs.systems.RenderSystem
import game.components.Position
import game.components.Rotation
import game.components.Size
import game.components.Sprite
import game.families.Renderable
import game.util.Settings
import generated.isEnemy
import javafx.geometry.Bounds
import javafx.scene.canvas.Canvas
import javafx.scene.image.Image
import javafx.scene.layout.StackPane
import javafx.scene.paint.Color

class RenderEntities(screen: StackPane, val bounds: Bounds) : RenderSystem(), EntityObserver {
    private val cachedImages: HashMap<String, Image> = hashMapOf()
    private val layers: Array<Canvas> = Array(5, { Canvas(bounds.width, bounds.height) })

    init {
        screen.children.addAll(layers)
    }

    override val entities: List<Entity>
        get() = Pool.family(Renderable)

    override fun render() {
        val background = layers[0].graphicsContext2D
        background.fill = Color.BLACK
        background.fillRect(0.0, 0.0, bounds.width, bounds.height)

        for (i in 1 until layers.size) {
            val graphics = layers[i].graphicsContext2D
            graphics.clearRect(0.0, 0.0, layers[i].width, layers[i].height)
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
                graphics.stroke = if (entity.isEnemy) Color.RED else Color.GREEN
                graphics.strokeRect(position.x, position.y, size.width, size.height)
            }
        }
    }
}