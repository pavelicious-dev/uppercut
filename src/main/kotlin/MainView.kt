import javafx.application.Application
import tornadofx.*

fun main(args: Array<String>) {
    Application.launch(ChartApp::class.java, *args)
}

class ChartApp : App() {
    override val primaryView = chartview::class

}

class chartview : View("Charts") {
    override val root = gridpane {
        canvas {
            width = 800.0
            height = 600.0
        }
    }
}
