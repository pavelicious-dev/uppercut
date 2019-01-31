package de.ppproductions.engine.systems

import de.ppproductions.ecs.*
import de.ppproductions.engine.components.Position
import de.ppproductions.engine.components.Rotation
import de.ppproductions.engine.components.Size
import javafx.scene.canvas.Canvas
import javafx.scene.paint.Color
import javafx.scene.shape.ArcType
import kotlin.math.max

class DrawRotationIndication(world: World, canvas: Canvas) : ComponentRenderer(world, canvas), Initializer {
    override val family: ComponentFamily
        get() = world.family(Position::class, Size::class, Rotation::class)


    override fun renderComponents(group: ComponentGroup) {
        val (pos: Position, size: Size, rot: Rotation) = group

        with(graphics) {
            stroke = Color.BLUEVIOLET
            save()
            translate(pos.x, pos.y)
            rotate(-rot.degrees)
            strokeLine(0.0, 0.0, max(size.width, size.height), 0.0)
            restore()
        }
    }
}