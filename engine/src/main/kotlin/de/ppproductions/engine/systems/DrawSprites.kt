package de.ppproductions.engine.systems

import de.ppproductions.ecs.*
import de.ppproductions.engine.components.Position
import de.ppproductions.engine.components.Rotation
import de.ppproductions.engine.components.Size
import de.ppproductions.engine.components.Sprite
import javafx.scene.canvas.Canvas
import javafx.scene.image.Image


class DrawSprites(world: World, canvas: Canvas) : ComponentRenderer(world, canvas), Initializer {
    private val cachedSprites: HashMap<String, Image> = hashMapOf()

    fun loadImage(fileName: String, size: Size): Image =
            cachedSprites.getOrPut(fileName) {
                Image(fileName, size.width, size.height, true, true)
            }

    override val family: ComponentFamily
        get() = world.family(Sprite::class, Position::class, Size::class, Rotation::class)

    override fun renderComponents(group: ComponentGroup) {
        val (sprite: Sprite, pos: Position, size: Size, rotation: Rotation) = group
        val image = loadImage(sprite.fileName, size)

        with(graphics) {
            save()
            translate(pos.x, pos.y)
            rotate(-rotation.degrees)
            drawImage(image, -size.width * 0.5, -size.height * 0.5)
            restore()
        }
    }
}