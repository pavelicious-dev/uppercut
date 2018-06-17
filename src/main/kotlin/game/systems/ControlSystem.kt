package game.systems

import ecs.ExecuteSystem
import ecs.Pool
import ecs.ofFamily
import game.components.*
import game.families.Renderable
import game.util.Utils
import generated.*
import javafx.geometry.Bounds

class ControlSystem(private val bounds: Bounds) : ExecuteSystem {

    private val controllable = Pool.entity ofFamily Renderable

    // TODO refactor into component
    private val playerSpeed = 100.0

    init {
        initializePlayer()

        Input.onMouseClicked += { _, _ ->
            val shooter = controllable.shooter
            if (shooter.canShoot)
                shooter.onShotFired.dispatch(controllable, ShotFired)
        }
    }

    private fun initializePlayer() {
        with(controllable) {
            name = "PLAYER"
            isPlayer = true

            health = Health(20)
            isDamagable = true

            addVelocity {  }
            addShooter { cooldown = 100L }

            with(sprite) {
                fileName = "player-ship.png"
                layer = 2
            }
            with(size) {
                width = 56.0
                height = 38.0
            }
            addCollider {  }

            with(position) {
                val size = controllable.get<Size>()
                x = bounds.width / 2.0 - size.width / 2.0
                y = bounds.height / 2.0 - size.height / 2.0
            }
        }
    }

    override fun execute(deltaTime: Double) {
        val horizontal = Input.horizontal * playerSpeed
        val vertical = Input.vertical * playerSpeed

        with(controllable) {
            shooter.target = Input.mousePosition
            velocity = Velocity(horizontal, vertical)
            rotation.degrees = Utils.angleBetween(position, Input.mousePosition)
        }
    }
}