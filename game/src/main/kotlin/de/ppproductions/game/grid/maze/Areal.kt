package de.ppproductions.game.grid.maze

import de.ppproductions.game.grid.Vector2Int

data class Areal(val location: Vector2Int, val size: Vector2Int) {

    companion object {
        val sizes: Set<Vector2Int> = setOf(
                Vector2Int(2, 2),
                Vector2Int(2, 3),
                Vector2Int(3, 2),
                Vector2Int(3, 3),
                Vector2Int(4, 4)
        )
    }
}
