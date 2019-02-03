/* GENERATED FILE; DO NOT EDIT */
@file:Suppress("unused", "RemoveExplicitTypeArguments")

package de.ppproductions.codegen

import kotlin.reflect.KClass

import de.ppproductions.ecs.Component
import de.ppproductions.ecs.EmptyComponent
import de.ppproductions.ecs.Entity
import de.ppproductions.ecs.World

import de.ppproductions.engine.util.Settings
import de.ppproductions.game.components.Player
import de.ppproductions.engine.Sprite
import de.ppproductions.engine.Transform
import de.ppproductions.game.components.Damage
import de.ppproductions.game.components.Shooter
import de.ppproductions.game.components.Health
import de.ppproductions.game.components.Damageable
import de.ppproductions.game.components.Target
import de.ppproductions.game.components.Enemy
import de.ppproductions.engine.Movement
import de.ppproductions.game.components.ToKill
import de.ppproductions.game.components.Cooldown
import de.ppproductions.game.components.Projectile
import de.ppproductions.engine.Collider


/* Component Type Indices and Arrays */
val capacity: Int = Settings.MAX_COMPONENTS

class GameWorld : World() {
    override val componentTypes: Map<KClass<out Component>, Int> = mapOf(Player::class to 0, Sprite::class to 1, Transform::class to 2, Damage::class to 3, Shooter::class to 4, Health::class to 5, Damageable::class to 6, Target::class to 7, Enemy::class to 8, Movement::class to 9, ToKill::class to 10, Cooldown::class to 11, Projectile::class to 12, Collider::class to 13)
    override val componentArrays: Array<Array<Component>> = arrayOf(Array<Component>(capacity) { EmptyComponent }, Array<Component>(capacity) { EmptyComponent }, Array<Component>(capacity) { EmptyComponent }, Array<Component>(capacity) { EmptyComponent }, Array<Component>(capacity) { EmptyComponent }, Array<Component>(capacity) { EmptyComponent }, Array<Component>(capacity) { EmptyComponent }, Array<Component>(capacity) { EmptyComponent }, Array<Component>(capacity) { EmptyComponent }, Array<Component>(capacity) { EmptyComponent }, Array<Component>(capacity) { EmptyComponent }, Array<Component>(capacity) { EmptyComponent }, Array<Component>(capacity) { EmptyComponent }, Array<Component>(capacity) { EmptyComponent })
}

/* Convenience Extension Functions for Tag-Components */
var Entity.isPlayer: Boolean get() = has<Player>(); set(value) = if (value) add<Player> { } else remove<Player>()
var Entity.isDamageable: Boolean get() = has<Damageable>(); set(value) = if (value) add<Damageable> { } else remove<Damageable>()
var Entity.isEnemy: Boolean get() = has<Enemy>(); set(value) = if (value) add<Enemy> { } else remove<Enemy>()
var Entity.isToKill: Boolean get() = has<ToKill>(); set(value) = if (value) add<ToKill> { } else remove<ToKill>()
var Entity.isProjectile: Boolean get() = has<Projectile>(); set(value) = if (value) add<Projectile> { } else remove<Projectile>()