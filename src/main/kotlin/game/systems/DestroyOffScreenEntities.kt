package game.systems

import ecs.*
import game.components.OffScreen

object DestroyOffScreenEntities : ReactiveSystem, CleanupSystem {
    override val entities: List<Entity>
        get() = Pool.family(OffScreen::class)

    override fun cleanup() {
        for (entity in entities)
            entity.destroy()
    }
}