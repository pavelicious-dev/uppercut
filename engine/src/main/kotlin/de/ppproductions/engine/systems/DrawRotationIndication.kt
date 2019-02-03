package de.ppproductions.engine.systems

import de.ppproductions.ecs.*
import de.ppproductions.engine.Transform
import javafx.scene.canvas.Canvas
import javafx.scene.paint.Color
import javafx.scene.shape.ArcType
import kotlin.math.max

class DrawRotationIndication(world: World, canvas: Canvas) : ComponentRenderer(world, canvas), Initializer {
    override val family: ComponentFamily
        get() = world.family(Transform::class)


    override fun renderComponents(group: ComponentGroup) {
        val (transform: Transform) = group
        val pos = transform.position

        with(graphics) {
            stroke = Color.BLUEVIOLET
            save()
            translate(pos.x, pos.y)
            rotate(-transform.rotation)
            // TODO(specify tile size or something)
            strokeLine(0.0, 0.0, 64.0, 0.0)
            restore()
        }
    }
}