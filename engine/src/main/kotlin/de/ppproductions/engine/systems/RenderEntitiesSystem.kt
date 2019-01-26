package de.ppproductions.engine.systems

import de.ppproductions.ecs.*
import de.ppproductions.ecs.Component
import de.ppproductions.engine.components.Position
import de.ppproductions.engine.components.Rotation
import de.ppproductions.engine.components.Size
import de.ppproductions.engine.components.Sprite
import de.ppproductions.engine.util.Utils
import javafx.geometry.Insets
import javafx.scene.image.ImageView
import javafx.scene.layout.*
import javafx.scene.paint.Color
import tornadofx.*
import kotlin.reflect.KClass


class RenderEntitiesSystem(world: World, screen: Region) : ComponentRenderer(world, screen), Initializer {
    override val family: ComponentFamily
        get() = world.family(Sprite::class, Position::class, Size::class, Rotation::class)

    override fun initialize() {
        super.initialize()
        region.background = Background(BackgroundFill(Color.WHITE, CornerRadii.EMPTY, Insets.EMPTY))
    }

    override fun render() {
        region.bindChildren(components.observable()) { group ->
            val (sprite: Sprite, pos: Position, size: Size, rotation: Rotation) = group
            val image = Utils.loadImage(sprite.fileName, size)

            // TODO(draw collider bounds in another system)
//            if (Settings.debugDraw.value) {
//                val rect = Rectangle(entity.size.width, entity.size.height)
//                with(rect) {
//                    fill = Color.TRANSPARENT
//                    stroke = if (entity.isPlayer) Color.LIMEGREEN else Color.DARKORANGE
//                }
//                node = StackPane(ImageView(image), rect)
//            } else {
//                node = StackPane(ImageView(image))
//            }
            return@bindChildren StackPane(ImageView(image)).also {
                it.translateX = pos.x - size.width / 2
                it.translateY = pos.y - size.height / 2
                it.rotate = rotation.degrees
            }
        }
    }
}