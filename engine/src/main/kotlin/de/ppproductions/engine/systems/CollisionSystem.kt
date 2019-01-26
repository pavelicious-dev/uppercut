package de.ppproductions.engine.systems

import de.ppproductions.ecs.*
import de.ppproductions.engine.components.Collider
import de.ppproductions.engine.components.CollisionEnter
import de.ppproductions.engine.components.CollisionExit
import de.ppproductions.engine.components.CollisionStay
import de.ppproductions.engine.util.Utils.collidesWith
import kotlin.reflect.KClass

class CollisionSystem(world: World) : Executer(world), ComponentObserver {
    override var components: List<ComponentGroup> = emptyList()

    override val family: ComponentFamily
        get() = world.family(Collider::class)


    override fun execute(deltaTime: Double) {
        val collisionList = components.map { it.component1<Collider>() }
        for (i in 0 until collisionList.size - 1)
            for (j in i + 1 until collisionList.size)
                checkForCollision(collisionList[i], collisionList[j])
    }


    private fun checkForCollision(c1: Collider, c2: Collider) =
            if (c1.bounds.collidesWith(c2.bounds)) {
                triggerEnterOrStay(c1, c2)
                triggerEnterOrStay(c2, c1)
            } else {
                triggerExitAndRemoveCollision(c1, c2)
            }


    private fun triggerEnterOrStay(c1: Collider, c2: Collider) =
            if (c1.collisions[c2.id]) {
                world.events publish CollisionStay(c1, c2)
            } else {
                c1.collisions[c2.id] = true
                world.events publish CollisionEnter(c1, c2)
            }


    private fun triggerExitAndRemoveCollision(c1: Collider, c2: Collider) {
        c1.collisions[c2.id] = false
        c2.collisions[c1.id] = false

        world.events publish CollisionExit(c1, c2)
        world.events publish CollisionExit(c2, c1)
    }
}