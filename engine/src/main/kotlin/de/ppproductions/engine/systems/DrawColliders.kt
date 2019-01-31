package de.ppproductions.engine.systems

import de.ppproductions.ecs.ComponentFamily
import de.ppproductions.ecs.ComponentGroup
import de.ppproductions.ecs.ComponentRenderer
import de.ppproductions.ecs.World
import de.ppproductions.engine.components.Collider
import de.ppproductions.engine.util.Utils.drawPolygon
import javafx.scene.canvas.Canvas
import javafx.scene.paint.Color

class DrawColliders(world: World, canvas: Canvas) : ComponentRenderer(world, canvas) {
    override val family: ComponentFamily
        get() = world.family(Collider::class)

    override fun renderComponents(group: ComponentGroup) {
        val (collider: Collider) = group
        val shape = collider.shape
        val bounds = shape.bounds
        val collides = collider.collisions.cardinality() > 0

        with(graphics) {
            stroke = if (collides) Color.RED else Color.GREEN
            drawPolygon(shape)

            stroke = if (collides) Color.ORANGE else Color.LIGHTGREEN
            strokeRect(bounds.position.x, bounds.position.y, bounds.size.x, bounds.size.y)
        }
    }
}