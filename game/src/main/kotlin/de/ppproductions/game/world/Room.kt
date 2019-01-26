package de.ppproductions.game.world

import javafx.scene.image.Image
import javafx.scene.paint.Color

class Room(val width: Int, val height: Int) {

    val grid: Grid<Tile> = Grid(width, height)

    fun print() {
        for (y in 0 until grid.rows) {
            for (x in 0 until grid.cols) {
                val data = grid[x, y].data
                when (data) {
                    Tile.FLOOR -> print("F")
                    Tile.WALL -> print("W")
                    Tile.SPAWN_ENEMY -> print("E")
                    Tile.SPAWN_PLAYER -> print("P")
                }
            }
            println()
        }
    }

    companion object {

        fun createFromImage(img: Image): Room {
            val width = img.width.toInt()
            val height = img.height.toInt()

            val room = Room(width, height)
            for (y in 0 until img.height.toInt()) {
                for (x in 0 until img.width.toInt()) {
                    val color = img.pixelReader.getColor(x, y)
                    room.grid[x, y].data = Tile.parse(color)
                }
            }

            return room
        }

    }

    enum class Tile {
        WALL,
        FLOOR,
        SPAWN_PLAYER,

        SPAWN_ENEMY;

        companion object {

            private val HASH_MAP: HashMap<Color, Tile> = hashMapOf(
                    Color.GRAY to Tile.WALL,
                    Color.WHITE to Tile.FLOOR,
                    Color.GREEN to Tile.SPAWN_PLAYER,
                    Color.YELLOW to Tile.SPAWN_ENEMY)

            fun parse(color: Color): Tile {
                return HASH_MAP.getValue(color)
            }

        }

    }

}
