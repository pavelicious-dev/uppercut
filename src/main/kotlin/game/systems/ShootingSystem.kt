package game.systems

import ecs.Entity
import ecs.ExecuteSystem
import ecs.Pool
import ecs.ReactiveSystem
import game.components.*
import java.util.concurrent.CompletableFuture.runAsync

class ShootingSystem : ReactiveSystem, ExecuteSystem {
    override val entities: List<Entity>
        get() = Pool.family(Shooter::class, Shot::class)

    override fun execute(deltaTime: Double) {
        for (entity in entities) {
            Pool.entity {
                add<Sprite> {
                    fileName = if (entity.has<Player>()) "laser-blue.png" else "laser-red.png"
                }
                add<Position> {
                    x = entity.get<Position>().x
                    y = entity.get<Position>().y
                }
                add<Rotation> {
                    degrees = entity.get<Rotation>().degrees
                }
                add<Velocity> {
                    horizontal = (entity.get<Shooter>().target.x - entity.get<Position>().x)
                    vertical = (entity.get<Shooter>().target.y - entity.get<Position>().y)
                }
                add<Size> {
                    width = 4.5
                    height = 18.5
                }
            }
            entity.get<Shooter>().canShoot = false
            entity.remove<Shot>()
            runAsync {
                Thread.sleep(entity.get<Shooter>().cooldown.toLong())
                entity.get<Shooter>().canShoot = true
            }
        }
    }


}