package de.ppproductions.engine.systems

import de.ppproductions.ecs.ComponentFamily
import de.ppproductions.ecs.Executer
import de.ppproductions.ecs.FamilyObserver
import de.ppproductions.ecs.World
import de.ppproductions.engine.Collider
import de.ppproductions.engine.CollisionEnter
import de.ppproductions.engine.CollisionExit
import de.ppproductions.engine.CollisionStay

class CollisionDetection(world: World) : Executer(world), FamilyObserver {
    override val family: ComponentFamily
        get() = world.family(Collider::class)


    override fun execute(deltaTime: Double) {
        val collisionList = components.map { it.component1<Collider>() }
        for (i in 0 until collisionList.size - 1)
            for (j in i + 1 until collisionList.size)
                checkForCollision(collisionList[i], collisionList[j])
    }


    private fun checkForCollision(c1: Collider, c2: Collider) {
        val previousCollision = c1.collisions[c2.id] || c2.collisions[c1.id]
        if (c1.shape.intersects(c2.shape)) when {
            previousCollision -> {
                world.events publish CollisionStay(c1, c2)
                world.events publish CollisionStay(c2, c1)
            }
            else -> {
                c1.collisions[c2.id] = true
                c2.collisions[c1.id] = true
                world.events publish CollisionEnter(c1, c2)
                world.events publish CollisionEnter(c2, c1)
            }
        }
        else when {
            previousCollision -> {
                c1.collisions[c2.id] = false
                c2.collisions[c1.id] = false
                world.events publish CollisionExit(c1, c2)
                world.events publish CollisionExit(c2, c1)
            }
        }
    }
}