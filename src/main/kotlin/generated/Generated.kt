/* GENERATED FILE; DO NOT EDIT */

@file:Suppress("unused", "RemoveExplicitTypeArguments")

package generated

import ecs.Component
import ecs.Entity
import game.components.*
import kotlin.reflect.KClass



/* Exact Component Number and indexed Types */
const val MAX_COMPONENTS = 12
val COMPONENT_TYPES: HashMap<KClass<out Component>, Int> = hashMapOf(
	Collider::class to 0,
	Damagable::class to 1,
	Enemy::class to 2,
	OffScreen::class to 3,
	Player::class to 4,
	Position::class to 5,
	Projectile::class to 6,
	Rotation::class to 7,
	Shooter::class to 8,
	Size::class to 9,
	Sprite::class to 10,
	Velocity::class to 11
)

val KClass<out Component>.index
    get() = COMPONENT_TYPES.getValue(this)



/* Extensions */
fun Entity.addCollider(init: Collider.() -> Unit) = add<Collider>(init)
val Entity.hasCollider: Boolean
    get() = hasComponent<Collider>()
var Entity.collider: Collider
    get() = get<Collider>()
    set(value) = add(value)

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
var Entity.position: Position
    get() = get<Position>()
    set(value) = add(value)

var Entity.isProjectile: Boolean
    get() = hasComponent<Projectile>()
    set(value) = if (value) add<Projectile> { } else remove<Projectile>()

fun Entity.addRotation(init: Rotation.() -> Unit) = add<Rotation>(init)
val Entity.hasRotation: Boolean
    get() = hasComponent<Rotation>()
var Entity.rotation: Rotation
    get() = get<Rotation>()
    set(value) = add(value)

fun Entity.addShooter(init: Shooter.() -> Unit) = add<Shooter>(init)
val Entity.hasShooter: Boolean
    get() = hasComponent<Shooter>()
var Entity.shooter: Shooter
    get() = get<Shooter>()
    set(value) = add(value)

fun Entity.addSize(init: Size.() -> Unit) = add<Size>(init)
val Entity.hasSize: Boolean
    get() = hasComponent<Size>()
var Entity.size: Size
    get() = get<Size>()
    set(value) = add(value)

fun Entity.addSprite(init: Sprite.() -> Unit) = add<Sprite>(init)
val Entity.hasSprite: Boolean
    get() = hasComponent<Sprite>()
var Entity.sprite: Sprite
    get() = get<Sprite>()
    set(value) = add(value)

fun Entity.addVelocity(init: Velocity.() -> Unit) = add<Velocity>(init)
val Entity.hasVelocity: Boolean
    get() = hasComponent<Velocity>()
var Entity.velocity: Velocity
    get() = get<Velocity>()
    set(value) = add(value)