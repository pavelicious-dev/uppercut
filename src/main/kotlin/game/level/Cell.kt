package game.level

import javafx.scene.paint.Color

enum class Cell {

    WALL,
    DOOR,
    FLOOR,
    SPAWN_PLAYER,
    SPAWN_ENEMY;

    companion object {
        val hashMap: HashMap<Color, Cell> = hashMapOf(
                Color.RED to Cell.DOOR,
                Color.GRAY to Cell.WALL,
                Color.WHITE to Cell.FLOOR,
                Color.GREEN to Cell.SPAWN_PLAYER,
                Color.YELLOW to Cell.SPAWN_ENEMY)

        fun parse(color: Color): Cell {
            return hashMap.getValue(color)
        }

    }

}
