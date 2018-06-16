/* GENERATED FILE; DO NOT EDIT */

@file:Suppress("unused", "RemoveExplicitTypeArguments")

package generated

import ecs.Component
import ecs.Entity
import game.components.*
import kotlin.reflect.KClass



/* Exact Component Number and indexed Types */
const val MAX_COMPONENTS = 10
val COMPONENT_TYPES: HashMap<KClass<out Component>, Int> = hashMapOf(
	Enemy::class to 0,
	OffScreen::class to 1,
	Player::class to 2,
	Position::class to 3,
	Rotation::class to 4,
	Shooter::class to 5,
	Shot::class to 6,
	Size::class to 7,
	Sprite::class to 8,
	Velocity::class to 9
)

val KClass<out Component>.index
   get() = COMPONENT_TYPES.getValue(this)



/* Extensions */
fun Entity.markAsEnemy() = add<Enemy> { }
val Entity.isEnemy: Boolean
   get() = hasComponent<Enemy>()


fun Entity.markAsOffScreen() = add<OffScreen> { }
val Entity.isOffScreen: Boolean
   get() = hasComponent<OffScreen>()


fun Entity.markAsPlayer() = add<Player> { }
val Entity.isPlayer: Boolean
   get() = hasComponent<Player>()


fun Entity.addPosition(init: Position.() -> Unit) = add<Position>(init)
val Entity.hasPosition: Boolean
   get() = hasComponent<Position>()
val Entity.position: Position
   get() = get<Position>()


fun Entity.addRotation(init: Rotation.() -> Unit) = add<Rotation>(init)
val Entity.hasRotation: Boolean
   get() = hasComponent<Rotation>()
val Entity.rotation: Rotation
   get() = get<Rotation>()


fun Entity.addShooter(init: Shooter.() -> Unit) = add<Shooter>(init)
val Entity.hasShooter: Boolean
   get() = hasComponent<Shooter>()
val Entity.shooter: Shooter
   get() = get<Shooter>()


fun Entity.markAsShot() = add<Shot> { }
val Entity.isShot: Boolean
   get() = hasComponent<Shot>()


fun Entity.addSize(init: Size.() -> Unit) = add<Size>(init)
val Entity.hasSize: Boolean
   get() = hasComponent<Size>()
val Entity.size: Size
   get() = get<Size>()


fun Entity.addSprite(init: Sprite.() -> Unit) = add<Sprite>(init)
val Entity.hasSprite: Boolean
   get() = hasComponent<Sprite>()
val Entity.sprite: Sprite
   get() = get<Sprite>()


fun Entity.addVelocity(init: Velocity.() -> Unit) = add<Velocity>(init)
val Entity.hasVelocity: Boolean
   get() = hasComponent<Velocity>()
val Entity.velocity: Velocity
   get() = get<Velocity>()
