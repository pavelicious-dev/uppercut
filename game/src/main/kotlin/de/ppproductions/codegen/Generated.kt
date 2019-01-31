/* GENERATED FILE; DO NOT EDIT */
@file:Suppress("unused", "RemoveExplicitTypeArguments")

package de.ppproductions.codegen

import de.ppproductions.ecs.Entity
import de.ppproductions.ecs.Component
import de.ppproductions.ecs.EmptyComponent

import de.ppproductions.engine.app.Uppercut
import de.ppproductions.engine.components.Collider
import de.ppproductions.engine.components.Position
import de.ppproductions.engine.components.Rotation
import de.ppproductions.engine.components.Size
import de.ppproductions.engine.components.Speed
import de.ppproductions.engine.components.Sprite
import de.ppproductions.engine.components.Velocity
import de.ppproductions.engine.util.Settings

import de.ppproductions.game.components.Cooldown
import de.ppproductions.game.components.Damagable
import de.ppproductions.game.components.Damage
import de.ppproductions.game.components.Enemy
import de.ppproductions.game.components.Health
import de.ppproductions.game.components.Player
import de.ppproductions.game.components.Projectile
import de.ppproductions.game.components.Shooter
import de.ppproductions.game.components.Target
import de.ppproductions.game.components.ToKill


/* Component Type Indices and Arrays */
val capacity: Int = Settings.MAX_COMPONENTS
object Generated {
    init {
        Uppercut.world.componentTypes = mapOf(Collider::class to 0, Position::class to 1, Rotation::class to 2, Size::class to 3, Speed::class to 4, Sprite::class to 5, Velocity::class to 6, Cooldown::class to 7, Damagable::class to 8, Damage::class to 9, Enemy::class to 10, Health::class to 11, Player::class to 12, Projectile::class to 13, Shooter::class to 14, Target::class to 15, ToKill::class to 16)
        Uppercut.world.componentArrays = arrayOf(Array<Component>(capacity) { EmptyComponent }, Array<Component>(capacity) { EmptyComponent }, Array<Component>(capacity) { EmptyComponent }, Array<Component>(capacity) { EmptyComponent }, Array<Component>(capacity) { EmptyComponent }, Array<Component>(capacity) { EmptyComponent }, Array<Component>(capacity) { EmptyComponent }, Array<Component>(capacity) { EmptyComponent }, Array<Component>(capacity) { EmptyComponent }, Array<Component>(capacity) { EmptyComponent }, Array<Component>(capacity) { EmptyComponent }, Array<Component>(capacity) { EmptyComponent }, Array<Component>(capacity) { EmptyComponent }, Array<Component>(capacity) { EmptyComponent }, Array<Component>(capacity) { EmptyComponent }, Array<Component>(capacity) { EmptyComponent }, Array<Component>(capacity) { EmptyComponent })
    }
}

/* Convenience Extension Functions */
fun Entity.addCollider(init: Collider.() -> Unit) = add<Collider>(init); val Entity.hasCollider: Boolean get() = has<Collider>(); var Entity.collider: Collider get() = get<Collider>(); set(value) = add(value)
fun Entity.addPosition(init: Position.() -> Unit) = add<Position>(init); val Entity.hasPosition: Boolean get() = has<Position>(); var Entity.position: Position get() = get<Position>(); set(value) = add(value)
fun Entity.addRotation(init: Rotation.() -> Unit) = add<Rotation>(init); val Entity.hasRotation: Boolean get() = has<Rotation>(); var Entity.rotation: Rotation get() = get<Rotation>(); set(value) = add(value)
fun Entity.addSize(init: Size.() -> Unit) = add<Size>(init); val Entity.hasSize: Boolean get() = has<Size>(); var Entity.size: Size get() = get<Size>(); set(value) = add(value)
fun Entity.addSpeed(init: Speed.() -> Unit) = add<Speed>(init); val Entity.hasSpeed: Boolean get() = has<Speed>(); var Entity.speed: Speed get() = get<Speed>(); set(value) = add(value)
fun Entity.addSprite(init: Sprite.() -> Unit) = add<Sprite>(init); val Entity.hasSprite: Boolean get() = has<Sprite>(); var Entity.sprite: Sprite get() = get<Sprite>(); set(value) = add(value)
fun Entity.addVelocity(init: Velocity.() -> Unit) = add<Velocity>(init); val Entity.hasVelocity: Boolean get() = has<Velocity>(); var Entity.velocity: Velocity get() = get<Velocity>(); set(value) = add(value)
fun Entity.addCooldown(init: Cooldown.() -> Unit) = add<Cooldown>(init); val Entity.hasCooldown: Boolean get() = has<Cooldown>(); var Entity.cooldown: Cooldown get() = get<Cooldown>(); set(value) = add(value)
var Entity.isDamagable: Boolean get() = has<Damagable>(); set(value) = if (value) add<Damagable> { } else remove<Damagable>()
fun Entity.addDamage(init: Damage.() -> Unit) = add<Damage>(init); val Entity.hasDamage: Boolean get() = has<Damage>(); var Entity.damage: Damage get() = get<Damage>(); set(value) = add(value)
var Entity.isEnemy: Boolean get() = has<Enemy>(); set(value) = if (value) add<Enemy> { } else remove<Enemy>()
fun Entity.addHealth(init: Health.() -> Unit) = add<Health>(init); val Entity.hasHealth: Boolean get() = has<Health>(); var Entity.health: Health get() = get<Health>(); set(value) = add(value)
var Entity.isPlayer: Boolean get() = has<Player>(); set(value) = if (value) add<Player> { } else remove<Player>()
var Entity.isProjectile: Boolean get() = has<Projectile>(); set(value) = if (value) add<Projectile> { } else remove<Projectile>()
fun Entity.addShooter(init: Shooter.() -> Unit) = add<Shooter>(init); val Entity.hasShooter: Boolean get() = has<Shooter>(); var Entity.shooter: Shooter get() = get<Shooter>(); set(value) = add(value)
fun Entity.addTarget(init: Target.() -> Unit) = add<Target>(init); val Entity.hasTarget: Boolean get() = has<Target>(); var Entity.target: Target get() = get<Target>(); set(value) = add(value)
var Entity.isToKill: Boolean get() = has<ToKill>(); set(value) = if (value) add<ToKill> { } else remove<ToKill>()