package game.systems.general

import ecs.*
import game.components.*
import generated.collider

object CollisionDetection : ReactiveSystem, ExecuteSystem {
    override val entities: List<Entity>
        get() = Pool.family(Collider::class)

    override fun execute(deltaTime: Double) {
        val collisionList = entities
        for (i in 0 until collisionList.size - 1) {
            for (j in i + 1 until collisionList.size) {
                val entity1 = collisionList[i]
                val entity2 = collisionList[j]
                val collider1 = entity1.collider
                val collider2 = entity2.collider

                if (collider1.bounds.intersects(collider2.bounds)) {
                    CollisionEvents.onCollisionEnter.dispatch(Collision(entity1, entity2))
                    CollisionEvents.onCollisionEnter.dispatch(Collision(entity2, entity1))
                } else {
                    CollisionEvents.onCollisionExit.dispatch(Collision(entity1, entity2))
                    CollisionEvents.onCollisionExit.dispatch(Collision(entity2, entity1))
                }
            }
        }
    }
}