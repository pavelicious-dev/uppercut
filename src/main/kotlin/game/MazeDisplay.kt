package game

import game.util.Vector2
import game.world.Maze
import javafx.application.Application
import javafx.geometry.Point2D
import javafx.scene.canvas.Canvas
import javafx.scene.layout.Pane
import javafx.scene.paint.Color
import tornadofx.*

class MazeApp : App() {
    override val primaryView = MazeDisplay::class
}

class MazeDisplay : View("Generated Maze") {
    override val root = Pane()

    init {
        val canvas = Canvas(600.0, 600.0)
        root.add(canvas)

        val size = 10.0
        val maze = Maze(60, 60)
        val graphics = canvas.graphicsContext2D
        graphics.stroke = Color.BLUEVIOLET

        for (cell in maze.grid.cells) {
            val walls = cell.data.walls
            val pos = Point2D(cell.x * size, cell.y * size)

            if (walls[Vector2.UP]!!)
                graphics.strokeLine(pos.x, pos.y, pos.x + size, pos.y)
            if (walls[Vector2.RIGHT]!!)
                graphics.strokeLine(pos.x + size, pos.y, pos.x + size, pos.y + size)
            if (walls[Vector2.DOWN]!!)
                graphics.strokeLine(pos.x, pos.y + size, pos.x + size, pos.y + size)
            if (walls[Vector2.LEFT]!!)
                graphics.strokeLine(pos.x, pos.y, pos.x, pos.y + size)
        }
    }
}

fun main(args: Array<String>) {
    Application.launch(MazeApp::class.java, *args)
    System.exit(0)
}
