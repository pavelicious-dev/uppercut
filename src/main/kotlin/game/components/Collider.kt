package game.components

import ecs.Component
import javafx.scene.shape.Rectangle

data class Collider(val position: Position = Position(),
                    val size: Size = Size(),
                    val rotation: Rotation = Rotation()) : Component() {

    val bounds: Rectangle
        get() {
            val rect = Rectangle(
                    position.x - size.width / 2,
                    position.y - size.height / 2,
                    size.width,
                    size.height)

            rect.rotate = rotation.degrees
            return rect
        }
}
