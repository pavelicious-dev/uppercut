package ecs.systems

import ecs.Entity
import kotlinx.coroutines.experimental.launch

interface EntityObserver {
    val entities: List<Entity>
}

abstract class EntitySystem : ExecuteSystem(), EntityObserver {
    override fun execute(deltaTime: Double) {
        for (entity in entities)
            launch { processEntity(entity, deltaTime) }
    }

    abstract fun processEntity(entity: Entity, deltaTime: Double)
}