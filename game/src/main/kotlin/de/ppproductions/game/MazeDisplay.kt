package de.ppproductions.game

import de.ppproductions.engine.util.Vector2
import de.ppproductions.game.world.maze.Maze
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


        val maze = Maze(30, 30)
        val time = measureTimeMillis {
            maze.generateAreals(12)
            maze.generateAisles()
        }
        val deadEnds = maze.deadEnds

        println("Generated a maze of ${maze.width} * ${maze.height} cells in $time ms")
        println("DeadEnds: ${maze.deadEnds.size}")
        println("Areals: ${maze.areals.size} {")
        maze.areals.forEach { println("\t$it") }
        println("}")


        val width = canvas.width / maze.width
        val height = canvas.height / maze.height

        for (cell in maze.grid.cells) {
            val walls = cell.data.walls
            val pos = Point2D(cell.x * width, cell.y * height)

            graphics.fill = when {
                cell == maze.startCell -> Color.LIGHTGREEN
                cell.data.belongsToAreal -> Color.LIGHTYELLOW
                cell.data.flanksAreal -> Color.LIGHTCYAN
                cell in deadEnds -> Color.LIGHTPINK
                else -> Color.WHITE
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
