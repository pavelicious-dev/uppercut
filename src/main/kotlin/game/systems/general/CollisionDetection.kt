package game.systems.general

import ecs.Entity
import ecs.Pool
import ecs.systems.EntityObserver
import ecs.systems.ExecuteSystem
import game.components.Collider
import game.components.Collision
import game.components.CollisionArguments
import game.util.collidesWith
import generated.collider
import generated.collision
import generated.hasCollision

object CollisionDetection : ExecuteSystem(), EntityObserver {
    override val entities: List<Entity>
        get() = Pool.family(Collider::class)

    override fun execute(deltaTime: Double) {
        val collisionList = entities
        for (i in 0 until collisionList.size - 1)
            for (j in i + 1 until collisionList.size)
                checkForCollision(collisionList[i], collisionList[j])
    }

    private fun checkForCollision(entity: Entity, other: Entity) {
        val collider1 = entity.collider
        val collider2 = other.collider

        if (collider1.bounds.collidesWith(collider2.bounds)) {
            triggerEnterOrStay(entity, other)
            triggerEnterOrStay(other, entity)
        } else {
            triggerExitAndRemoveCollision(entity, other)
            triggerExitAndRemoveCollision(other, entity)
        }
    }

    private fun triggerEnterOrStay(entity: Entity, other: Entity) {
        val args = CollisionArguments(entity, other)
        if (entity.hasCollision) {
            Collision.onCollisionStay.dispatch(args)
        } else {
            entity.collision = Collision(with = other)
            Collision.onCollisionEnter.dispatch(args)
        }
    }

    private fun triggerExitAndRemoveCollision(entity: Entity, other: Entity) {
        Collision.onCollisionExit.dispatch(CollisionArguments(entity, other))
        entity.remove<Collision>()
    }
}