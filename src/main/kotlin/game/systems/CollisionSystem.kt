package game.systems

import ecs.Entity
import ecs.ExecuteSystem
import ecs.Pool
import ecs.ReactiveSystem
import game.components.Collider
import game.components.Collision
import game.components.CollisionEnter
import game.components.CollisionExit
import generated.addCollision
import generated.collider
import generated.hasCollision

object CollisionSystem : ReactiveSystem, ExecuteSystem {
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
                    collider1.onCollisionEnter.dispatch(entity1, CollisionEnter(entity2))
                    collider2.onCollisionEnter.dispatch(entity2, CollisionEnter(entity1))
                } else {
                    collider1.onCollisionExit.dispatch(entity1, CollisionExit(entity2))
                    collider2.onCollisionExit.dispatch(entity2, CollisionExit(entity1))
                }
            }
        }
    }
}