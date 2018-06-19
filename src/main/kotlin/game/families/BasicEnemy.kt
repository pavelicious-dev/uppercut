package game.families

import ecs.Family
import game.components.Damagable
import game.components.Enemy
import game.components.Health

object BasicEnemy : Family(null, Enemy::class, Health::class, Damagable::class)