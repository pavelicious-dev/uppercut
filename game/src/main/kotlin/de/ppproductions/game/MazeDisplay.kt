package de.ppproductions.game

import de.ppproductions.game.grid.maze.Maze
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
        val canvas = Canvas(1280.0, 960.0)
        val graphics = canvas.graphicsContext2D
        graphics.stroke = Color.BLACK
        root.add(canvas)


        val maze = Maze(64, 48)
        val time = measureTimeMillis {
            maze.generateAreals(16)
            maze.generateAisles()
        }
        val deadEnds = maze.deadEnds

        println("Generated a maze of ${maze.width} * ${maze.height} (${maze.width * maze.height}) cells in $time ms")
        println("DeadEnds: ${maze.deadEnds.size}")
        println("Areals: ${maze.areals.size}")

        val width = canvas.width / maze.width
        val height = canvas.height / maze.height

        for (cell in maze.grid.cells) {
            graphics.fill = when {
                cell == maze.startCell -> Color.LIGHTGREEN
                cell.data.belongsToAreal -> Color.LIGHTYELLOW
                cell.data.flanksAreal -> Color.LIGHTCYAN
                cell in deadEnds -> Color.LIGHTPINK
                else -> Color.WHITE
            }

            val pos = Point2D(cell.coordinate.x * width, cell.coordinate.y * height)
            graphics.fillRect(pos.x, pos.y, pos.x + width, pos.y + height)

            val tile = cell.data
            if (tile.topWall)
                graphics.strokeLine(pos.x, pos.y, pos.x + width, pos.y)
            if (tile.bottomWall)
                graphics.strokeLine(pos.x, pos.y + height, pos.x + width, pos.y + height)

            if (tile.rightWall)
                graphics.strokeLine(pos.x + width, pos.y, pos.x + width, pos.y + height)
            if (tile.leftWall)
                graphics.strokeLine(pos.x, pos.y, pos.x, pos.y + height)
        }
    }
}

fun main(args: Array<String>) {
    Application.launch(MazeApp::class.java, *args)
}
