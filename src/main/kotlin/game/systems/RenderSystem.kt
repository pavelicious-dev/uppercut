package game.systems

import ecs.*
import game.components.Position
import game.components.Rotation
import game.components.Size
import game.components.Sprite
import javafx.scene.canvas.Canvas
import javafx.scene.image.Image

class RenderSystem(val canvas: Canvas) : ExecuteSystem, ReactiveSystem {
    val cachedImages: HashMap<String, Image> = hashMapOf()

    override val entities: List<Entity>
        get() = Pool.family(Sprite::class, Position::class, Size::class, Rotation::class)

    override fun execute(deltaTime: Double) {
        val graphics = canvas.graphicsContext2D
        graphics.clearRect(0.0, 0.0, canvas.width, canvas.height)

        for (entity in entities) {
            val sprite = entity.get<Sprite>()
            val position = entity.get<Position>()
            val size = entity.get<Size>()
            val rotation = entity.get<Rotation>()

            val image = cachedImages.getOrPut(sprite.fileName, { Image(sprite.fileName) })

            graphics.save()
            graphics.translate(position.x, position.y)
            graphics.rotate(rotation.degrees)
            graphics.drawImage(image, 0.0, 0.0, size.width, size.height)
            graphics.restore()
        }
    }
}