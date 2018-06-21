/* GENERATED FILE; DO NOT EDIT */

@file:Suppress("unused", "RemoveExplicitTypeArguments")

package generated

import ecs.Component
import ecs.Entity
import game.components.Collider
import game.components.Collision
import game.components.Cooldown
import game.components.Damagable
import game.components.Damage
import game.components.Enemy
import game.components.Health
import game.components.Player
import game.components.Position
import game.components.Projectile
import game.components.Rotation
import game.components.Shooter
import game.components.Size
import game.components.Speed
import game.components.Sprite
import game.components.Target
import game.components.ToKill
import game.components.Velocity
import kotlin.reflect.KClass



/* Exact Component Number and indexed Types */
const val MAX_COMPONENTS = 18
val COMPONENT_TYPES: HashMap<KClass<out Component>, Int> = hashMapOf(
	Collider::class to 0,
	Collision::class to 1,
	Cooldown::class to 2,
	Damagable::class to 3,
	Damage::class to 4,
	Enemy::class to 5,
	Health::class to 6,
	Player::class to 7,
	Position::class to 8,
	Projectile::class to 9,
	Rotation::class to 10,
	Shooter::class to 11,
	Size::class to 12,
	Speed::class to 13,
	Sprite::class to 14,
	Target::class to 15,
	ToKill::class to 16,
	Velocity::class to 17
)

val KClass<out Component>.index
    get() = COMPONENT_TYPES.getValue(this)



/* Extensions */
fun Entity.addCollider(init: Collider.() -> Unit) = add<Collider>(init)
val Entity.hasCollider: Boolean
    get() = has<Collider>()
var Entity.collider: Collider
    get() = get<Collider>()
    set(value) = add(value)

fun Entity.addCollision(init: Collision.() -> Unit) = add<Collision>(init)
val Entity.hasCollision: Boolean
    get() = has<Collision>()
var Entity.collision: Collision
    get() = get<Collision>()
    set(value) = add(value)

fun Entity.addCooldown(init: Cooldown.() -> Unit) = add<Cooldown>(init)
val Entity.hasCooldown: Boolean
    get() = has<Cooldown>()
var Entity.cooldown: Cooldown
    get() = get<Cooldown>()
    set(value) = add(value)

var Entity.isDamagable: Boolean
    get() = has<Damagable>()
    set(value) = if (value) add<Damagable> { } else remove<Damagable>()

fun Entity.addDamage(init: Damage.() -> Unit) = add<Damage>(init)
val Entity.hasDamage: Boolean
    get() = has<Damage>()
var Entity.damage: Damage
    get() = get<Damage>()
    set(value) = add(value)

var Entity.isEnemy: Boolean
    get() = has<Enemy>()
    set(value) = if (value) add<Enemy> { } else remove<Enemy>()

fun Entity.addHealth(init: Health.() -> Unit) = add<Health>(init)
val Entity.hasHealth: Boolean
    get() = has<Health>()
var Entity.health: Health
    get() = get<Health>()
    set(value) = add(value)

var Entity.isPlayer: Boolean
    get() = has<Player>()
    set(value) = if (value) add<Player> { } else remove<Player>()

fun Entity.addPosition(init: Position.() -> Unit) = add<Position>(init)
val Entity.hasPosition: Boolean
    get() = has<Position>()
var Entity.position: Position
    get() = get<Position>()
    set(value) = add(value)

var Entity.isProjectile: Boolean
    get() = has<Projectile>()
    set(value) = if (value) add<Projectile> { } else remove<Projectile>()

fun Entity.addRotation(init: Rotation.() -> Unit) = add<Rotation>(init)
val Entity.hasRotation: Boolean
    get() = has<Rotation>()
var Entity.rotation: Rotation
    get() = get<Rotation>()
    set(value) = add(value)

fun Entity.addShooter(init: Shooter.() -> Unit) = add<Shooter>(init)
val Entity.hasShooter: Boolean
    get() = has<Shooter>()
var Entity.shooter: Shooter
    get() = get<Shooter>()
    set(value) = add(value)

fun Entity.addSize(init: Size.() -> Unit) = add<Size>(init)
val Entity.hasSize: Boolean
    get() = has<Size>()
var Entity.size: Size
    get() = get<Size>()
    set(value) = add(value)

fun Entity.addSpeed(init: Speed.() -> Unit) = add<Speed>(init)
val Entity.hasSpeed: Boolean
    get() = has<Speed>()
var Entity.speed: Speed
    get() = get<Speed>()
    set(value) = add(value)

fun Entity.addSprite(init: Sprite.() -> Unit) = add<Sprite>(init)
val Entity.hasSprite: Boolean
    get() = has<Sprite>()
var Entity.sprite: Sprite
    get() = get<Sprite>()
    set(value) = add(value)

fun Entity.addTarget(init: Target.() -> Unit) = add<Target>(init)
val Entity.hasTarget: Boolean
    get() = has<Target>()
var Entity.target: Target
    get() = get<Target>()
    set(value) = add(value)

var Entity.isToKill: Boolean
    get() = has<ToKill>()
    set(value) = if (value) add<ToKill> { } else remove<ToKill>()

fun Entity.addVelocity(init: Velocity.() -> Unit) = add<Velocity>(init)
val Entity.hasVelocity: Boolean
    get() = has<Velocity>()
var Entity.velocity: Velocity
    get() = get<Velocity>()
    set(value) = add(value)