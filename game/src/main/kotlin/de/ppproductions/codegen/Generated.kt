/* GENERATED FILE; DO NOT EDIT */
@file:Suppress("unused", "RemoveExplicitTypeArguments")

package de.ppproductions.codegen

import kotlin.reflect.KClass

import de.ppproductions.ecs.Component
import de.ppproductions.ecs.EmptyComponent
import de.ppproductions.ecs.Entity
import de.ppproductions.ecs.World

import de.ppproductions.engine.util.Settings
import de.ppproductions.game.components.ToKill
import de.ppproductions.game.components.Damage
import de.ppproductions.engine.Collider
import de.ppproductions.engine.Movement
import de.ppproductions.game.components.Damageable
import de.ppproductions.game.components.Enemy
import de.ppproductions.engine.Sprite
import de.ppproductions.game.components.Shooter
import de.ppproductions.game.components.Cooldown
import de.ppproductions.game.components.Health
import de.ppproductions.game.components.Target
import de.ppproductions.game.components.Player
import de.ppproductions.engine.Transform
import de.ppproductions.game.components.Projectile


/* Component Type Indices and Arrays */
val capacity: Int = Settings.MAX_COMPONENTS

class GameWorld : World() {
    override val componentTypes: Map<KClass<out Component>, Int> = mapOf(ToKill::class to 0, Damage::class to 1, Collider::class to 2, Movement::class to 3, Damageable::class to 4, Enemy::class to 5, Sprite::class to 6, Shooter::class to 7, Cooldown::class to 8, Health::class to 9, Target::class to 10, Player::class to 11, Transform::class to 12, Projectile::class to 13)
    override val componentArrays: Array<Array<Component>> = arrayOf(Array<Component>(capacity) { EmptyComponent }, Array<Component>(capacity) { EmptyComponent }, Array<Component>(capacity) { EmptyComponent }, Array<Component>(capacity) { EmptyComponent }, Array<Component>(capacity) { EmptyComponent }, Array<Component>(capacity) { EmptyComponent }, Array<Component>(capacity) { EmptyComponent }, Array<Component>(capacity) { EmptyComponent }, Array<Component>(capacity) { EmptyComponent }, Array<Component>(capacity) { EmptyComponent }, Array<Component>(capacity) { EmptyComponent }, Array<Component>(capacity) { EmptyComponent }, Array<Component>(capacity) { EmptyComponent }, Array<Component>(capacity) { EmptyComponent })
}

/* Convenience Extension Functions for Tag-Components */
var Entity.isToKill: Boolean get() = has<ToKill>(); set(value) = if (value) add<ToKill> { } else remove<ToKill>()
var Entity.isDamageable: Boolean get() = has<Damageable>(); set(value) = if (value) add<Damageable> { } else remove<Damageable>()
var Entity.isEnemy: Boolean get() = has<Enemy>(); set(value) = if (value) add<Enemy> { } else remove<Enemy>()
var Entity.isPlayer: Boolean get() = has<Player>(); set(value) = if (value) add<Player> { } else remove<Player>()
var Entity.isProjectile: Boolean get() = has<Projectile>(); set(value) = if (value) add<Projectile> { } else remove<Projectile>()