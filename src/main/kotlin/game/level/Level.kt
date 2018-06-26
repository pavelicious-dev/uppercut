package game.level

class Level(val width: Int, val height: Int) {

    val cells: ArrayList<Cell> = ArrayList(width * height)

    fun addCell(cell: Cell){
        cells.add(cell)
    }

}