package de.ppproductions.engine.app

import de.ppproductions.ecs.*
import de.ppproductions.engine.app.Uppercut.world
import javafx.event.EventHandler
import javafx.scene.Parent
import javafx.scene.control.CheckBox
import javafx.scene.control.TitledPane
import javafx.scene.layout.Pane
import javafx.scene.layout.VBox
import javafx.scene.text.Text
import tornadofx.*


// TODO(refactor into RenderSystem)
class SystemsWindow : View() {
    private val executer = TitledPane().also { it.text = "Execute Systems" }
    private val renderer = TitledPane().also { it.text = "Render Systems" }

    override val root = VBox(executer, renderer)

    init {
        world.events[SystemAdded::class] += EventListener {
            val system = it.system
            when (system) {
                is Executer -> executer.addChildIfPossible(system.toView())
                is Renderer -> renderer.addChildIfPossible(system.toView())
            }
        }
    }

    private fun System.toView(): CheckBox {
        return CheckBox().also {
            it.text = this::class.simpleName?.removeSuffix("System")
            it.isSelected = isActive
            it.onAction = EventHandler { event ->
                isActive = it.isSelected
            }
        }
    }
}
