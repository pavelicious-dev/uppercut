package de.ppproductions.game.world.maze

import de.ppproductions.engine.util.Vector2

data class Areal(val location: Vector2, val size: Vector2) {

    companion object {
        val SIZES: List<Vector2> = listOf(
                Vector2(2, 2),
                Vector2(2, 3),
                Vector2(3, 2),
                Vector2(3, 3),
                Vector2(4, 4)
        )
    }
}
