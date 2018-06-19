package game.families

import ecs.Family
import game.components.Damage
import game.components.Shooter

object ShootingEnemy : Family (BasicEnemy, Shooter::class, Damage::class)