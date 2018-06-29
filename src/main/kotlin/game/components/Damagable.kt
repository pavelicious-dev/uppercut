package game.components

import ecs.Component
import ecs.Requires

@Requires(Health::class)
class Damagable : Component()