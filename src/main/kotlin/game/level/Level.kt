package game.level

class Level(val width: Int, val height: Int) {

    val tiles: ArrayList<Tile> = ArrayList(width * height)

    fun addCell(tile: Tile){
        tiles.add(tile)
    }

}