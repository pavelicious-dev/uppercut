package game.components

import ecs.Component
import java.util.*
import kotlin.concurrent.fixedRateTimer
import kotlin.concurrent.timer

data class Shooter(var cooldown: Double = 1000.0,
                   var canShoot: Boolean = true,
                   var target: Position = Position(),
                   val timer: Timer = Timer()) : Component