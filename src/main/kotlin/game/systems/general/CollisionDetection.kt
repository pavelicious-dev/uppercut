package game.systems.general

import ecs.Entity
import ecs.Pool
import ecs.systems.EntityObserver
import ecs.systems.ExecuteSystem
import game.components.Collider
import game.components.Collision
import generated.collider

object CollisionDetection : ExecuteSystem(), EntityObserver {
    override val entities: List<Entity>
        get() = Pool.family(Collider::class)

    override fun execute(deltaTime: Double) {
        val collisionList = entities
        for (i in 0 until collisionList.size - 1)
            for (j in i + 1 until collisionList.size)
                checkForCollision(collisionList[i], collisionList[j])
    }

    fun checkForCollision(entity1: Entity, entity2: Entity) {
        val collider1 = entity1.collider
        val collider2 = entity2.collider

        if (collider1.bounds.intersects(collider2.bounds)) {
            Collider.onCollisionEnter.dispatch(Collision(entity1, entity2))
            Collider.onCollisionEnter.dispatch(Collision(entity2, entity1))
        } else {
            Collider.onCollisionExit.dispatch(Collision(entity1, entity2))
            Collider.onCollisionExit.dispatch(Collision(entity2, entity1))
        }
    }
}