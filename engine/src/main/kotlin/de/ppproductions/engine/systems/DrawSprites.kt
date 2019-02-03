package de.ppproductions.engine.systems

import de.ppproductions.ecs.*
import de.ppproductions.engine.Size
import de.ppproductions.engine.Sprite
import de.ppproductions.engine.Transform
import javafx.scene.canvas.Canvas
import javafx.scene.image.Image


class DrawSprites(world: World, canvas: Canvas) : ComponentRenderer(world, canvas), Initializer {
    private val cachedSprites: HashMap<String, Image> = hashMapOf()

    fun loadImage(fileName: String, size: Size): Image =
            cachedSprites.getOrPut(fileName) {
                Image(fileName, size.x, size.y, true, true)
            }

    override val family: ComponentFamily
        get() = world.family(Transform::class, Sprite::class)

    override fun renderComponents(group: ComponentGroup) {
        val (transform: Transform, sprite: Sprite) = group

        val pos = transform.position
        val size = sprite.size

        val image = loadImage(sprite.fileName, size)
        val scaled = size * transform.scale

        with(graphics) {
            save()
            translate(pos.x, pos.y)
            rotate(-transform.rotation)
            drawImage(image, -scaled.x * 0.5, -scaled.y * 0.5, scaled.x, scaled.y)
            restore()
        }
    }
}