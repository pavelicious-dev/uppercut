/* GENERATED FILE; DO NOT EDIT */

@file:Suppress("unused", "RemoveExplicitTypeArguments")

package generated

import ecs.Component
import ecs.Entity
import game.components.*
import kotlin.reflect.KClass



/* Exact Component Number and indexed Types */
const val MAX_COMPONENTS = 14
val COMPONENT_TYPES: HashMap<KClass<out Component>, Int> = hashMapOf(
	Collider::class to 0,
	Collision::class to 1,
	Damagable::class to 2,
	Enemy::class to 3,
	OffScreen::class to 4,
	Player::class to 5,
	Position::class to 6,
	Projectile::class to 7,
	Rotation::class to 8,
	Shooter::class to 9,
	Shooting::class to 10,
	Size::class to 11,
	Sprite::class to 12,
	Velocity::class to 13
)

val KClass<out Component>.index
    get() = COMPONENT_TYPES.getValue(this)



/* Extensions */
fun Entity.addCollider(init: Collider.() -> Unit) = add<Collider>(init)
val Entity.hasCollider: Boolean
    get() = hasComponent<Collider>()
val Entity.collider: Collider
    get() = get<Collider>()

fun Entity.addCollision(init: Collision.() -> Unit) = add<Collision>(init)
val Entity.hasCollision: Boolean
    get() = hasComponent<Collision>()
val Entity.collision: Collision
    get() = get<Collision>()

var Entity.isDamagable: Boolean
    get() = hasComponent<Damagable>()
    set(value) = if (value) add<Damagable> { } else remove<Damagable>()

var Entity.isEnemy: Boolean
    get() = hasComponent<Enemy>()
    set(value) = if (value) add<Enemy> { } else remove<Enemy>()

var Entity.isOffScreen: Boolean
    get() = hasComponent<OffScreen>()
    set(value) = if (value) add<OffScreen> { } else remove<OffScreen>()

var Entity.isPlayer: Boolean
    get() = hasComponent<Player>()
    set(value) = if (value) add<Player> { } else remove<Player>()

fun Entity.addPosition(init: Position.() -> Unit) = add<Position>(init)
val Entity.hasPosition: Boolean
    get() = hasComponent<Position>()
val Entity.position: Position
    get() = get<Position>()

var Entity.isProjectile: Boolean
    get() = hasComponent<Projectile>()
    set(value) = if (value) add<Projectile> { } else remove<Projectile>()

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

var Entity.isShooting: Boolean
    get() = hasComponent<Shooting>()
    set(value) = if (value) add<Shooting> { } else remove<Shooting>()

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