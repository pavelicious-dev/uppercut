package game.systems.general

import ecs.Entity
import ecs.Pool
import ecs.systems.EntityObserver
import ecs.systems.RenderSystem
import game.WORLD_BOUNDS
import game.components.Position
import game.components.Rotation
import game.components.Size
import game.components.Sprite
import game.families.Renderable
import game.util.Settings
import game.util.center
import generated.collider
import generated.hasCollider
import generated.isEnemy
import javafx.geometry.Bounds
import javafx.scene.canvas.Canvas
import javafx.scene.image.Image
import javafx.scene.layout.StackPane
import javafx.scene.paint.Color

class RenderEntities(screen: StackPane) : RenderSystem(), EntityObserver {
    private val cachedImages: HashMap<String, Image> = hashMapOf()
    private val layers: Array<Canvas> = Array(5, {
        Canvas(WORLD_BOUNDS.width, WORLD_BOUNDS.height)
    })

    init {
        screen.children.addAll(layers)
    }

    override val entities: List<Entity>
        get() = Pool.family(Renderable)

    override fun render() {
        val background = layers[0].graphicsContext2D
        background.fill = Color.BLACK
        background.fillRect(0.0, 0.0, WORLD_BOUNDS.width, WORLD_BOUNDS.height)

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

            val center = center(position, size)
            val drawPos = center.copy(center.x - size.width, center.y - size.height)

            graphics.save()
            graphics.translate(position.x, position.y)
            graphics.rotate(rotation.degrees)
            graphics.translate(-size.width / 2, -size.height / 2)
            graphics.drawImage(image, 0.0, 0.0, size.width, size.height)

            if (Settings.debugDraw.value) {
                graphics.stroke = if (entity.isEnemy) Color.RED else Color.GREEN
                graphics.strokeRect(0.0, 0.0, size.width, size.height)
            }

            graphics.restore()

            // draw collider
            if (entity.hasCollider) {
                val bounds = entity.collider.bounds
                graphics.stroke = if (entity.isEnemy) Color.ORANGE else Color.LIMEGREEN
                graphics.strokeRect(drawPos.x, drawPos.y, bounds.width, bounds.height)
            }


        }
    }
}