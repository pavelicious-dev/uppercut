package game.systems

import ecs.*
import game.components.Position
import game.components.Sprite
import javafx.scene.canvas.Canvas
import javafx.scene.image.Image

class RenderSystem(val canvas: Canvas) : ExecuteSystem, ReactiveSystem {
    val cachedImages: HashMap<String, Image> = hashMapOf()

    override val entities: Set<Entity>
        get() = Pool.family(Sprite::class, Position::class)

    override fun execute(deltaTime: Float) {
        for (entity in entities) {
            val sprite = entity.get<Sprite>()
            val position = entity.get<Position>()

            with (canvas.graphicsContext2D) {
                val image = cachedImages.getOrPut(sprite.fileName, { Image(sprite.fileName) })
                drawImage(image, position.x, position.y)
            }
        }
    }
}