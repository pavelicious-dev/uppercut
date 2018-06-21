package game.systems.general

import ecs.Entity
import ecs.Pool
import ecs.systems.EntityObserver
import ecs.systems.RenderSystem
import game.families.Renderable
import game.util.Settings
import game.util.loadImage
import generated.*
import javafx.geometry.Insets
import javafx.scene.image.ImageView
import javafx.scene.layout.*
import javafx.scene.paint.Color
import javafx.scene.shape.Rectangle
import tornadofx.*

class RenderEntities(val screen: Region) : RenderSystem(), EntityObserver {

    override val entities: List<Entity>
        get() = Pool.family(Renderable)

    init {
        screen.background = Background(BackgroundFill(Color.BLACK, CornerRadii.EMPTY, Insets.EMPTY))
    }

    override fun render() {
        screen.bindChildren(entities.observable(), { entity ->
            val image = loadImage(entity.sprite.fileName, entity.size)
            val node: StackPane

            if (Settings.debugDraw.value) {
                val rect = Rectangle(entity.size.width, entity.size.height)
                with(rect) {
                    fill = Color.TRANSPARENT
                    stroke = if (entity.isPlayer) Color.LIMEGREEN else Color.DARKORANGE
                }
                node = StackPane(ImageView(image), rect)
            } else {
                node = StackPane(ImageView(image))
            }

            with(node) {
                translateX = entity.position.x - entity.size.width / 2
                translateY = entity.position.y - entity.size.height / 2
                rotate = entity.rotation.degrees
            }
            return@bindChildren node
        })
    }
}