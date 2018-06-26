package game.level

import javafx.scene.paint.Color

enum class Tile {

    WALL,
    DOOR,
    FLOOR,
    SPAWN_PLAYER,
    SPAWN_ENEMY;

    companion object {
        val HASH_MAP: HashMap<Color, Tile> = hashMapOf(
                Color.RED to Tile.DOOR,
                Color.GRAY to Tile.WALL,
                Color.WHITE to Tile.FLOOR,
                Color.GREEN to Tile.SPAWN_PLAYER,
                Color.YELLOW to Tile.SPAWN_ENEMY)

        fun parse(color: Color): Tile {
            return HASH_MAP.getValue(color)
        }

    }

}
