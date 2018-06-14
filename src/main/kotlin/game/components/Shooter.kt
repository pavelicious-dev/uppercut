package game.components

import ecs.Component
import ecs.Event
import javafx.animation.Timeline
import java.util.*
import kotlin.concurrent.fixedRateTimer
import kotlin.concurrent.timer

data class Shooter(var cooldown: Long = 1000L,
                   var canShoot: Boolean = true,
                   var target: Position = Position()) : Component