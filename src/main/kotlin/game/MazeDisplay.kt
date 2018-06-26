package game

import game.util.Vector2
import game.world.Maze
import javafx.application.Application
import javafx.geometry.Point2D
import javafx.scene.canvas.Canvas
import javafx.scene.layout.Pane
import javafx.scene.paint.Color
import tornadofx.*
import kotlin.system.measureTimeMillis

class MazeApp : App() {
    override val primaryView = MazeDisplay::class
}

class MazeDisplay : View("Generated Maze") {
    override val root = Pane()

    init {
        val canvas = Canvas(800.0, 800.0)
        val graphics = canvas.graphicsContext2D
        graphics.stroke = Color.BLACK
        root.add(canvas)


        val maze = Maze(80, 80)
        val time = measureTimeMillis {
            maze.generate()
        }
        println("Generated a maze of ${maze.width} * ${maze.height} cells in $time ms")
        val deadEnds = maze.deadEnds

        val width = canvas.width / maze.width
        val height = canvas.height / maze.height

        for (cell in maze.grid.cells) {
            val walls = cell.data.walls
            val pos = Point2D(cell.x * width, cell.y * height)

            graphics.fill = if (cell == maze.startCell) Color.LIGHTGREEN else {
                if (cell in deadEnds) Color.LIGHTPINK else Color.WHITE
            }
            graphics.fillRect(pos.x, pos.y, pos.x + width, pos.y + height)

            if (walls[Vector2.UP]!!)
                graphics.strokeLine(pos.x, pos.y, pos.x + width, pos.y)
            if (walls[Vector2.RIGHT]!!)
                graphics.strokeLine(pos.x + width, pos.y, pos.x + width, pos.y + height)
            if (walls[Vector2.DOWN]!!)
                graphics.strokeLine(pos.x, pos.y + height, pos.x + width, pos.y + height)
            if (walls[Vector2.LEFT]!!)
                graphics.strokeLine(pos.x, pos.y, pos.x, pos.y + height)
        }
    }
}

fun main(args: Array<String>) {
    Application.launch(MazeApp::class.java, *args)
    System.exit(0)
}
