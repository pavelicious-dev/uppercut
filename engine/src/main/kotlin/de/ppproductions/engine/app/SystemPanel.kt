package de.ppproductions.engine.app

import de.ppproductions.ecs.*
import de.ppproductions.engine.KeyPressed
import de.ppproductions.engine.SystemAdded
import javafx.event.EventHandler
import javafx.scene.control.CheckBox
import javafx.scene.control.TitledPane
import javafx.scene.input.KeyCode
import javafx.scene.layout.Region
import javafx.scene.layout.VBox
import tornadofx.*


class SystemPanel(val world: World) : Region() {
    private val executer = TitledPane().also {
        it.isFocusTraversable = false
        it.text = "Execute Systems"
    }
    private val renderer = TitledPane().also {
        it.isFocusTraversable = false
        it.text = "Render Systems"
    }

    private var isShowing: Boolean = true

    init {
        vbox {
            add(executer)
            add(renderer)
        }

        world.events[SystemAdded::class] += EventListener {
            val system = it.system
            when (system) {
                is Executer -> executer.addChildIfPossible(system.toView())
                is Renderer -> renderer.addChildIfPossible(system.toView())
            }
        }

        world.events[KeyPressed::class] += EventListener({ it.key == KeyCode.DEAD_CIRCUMFLEX }) {
            if (isShowing) hide() else show()
            isShowing = !isShowing
        }
    }

    private fun System.toView(): CheckBox {
        return CheckBox().also {
            it.text = this::class.simpleName
            it.isSelected = isActive
            it.isFocusTraversable = false
            it.onAction = EventHandler { event ->
                isActive = it.isSelected
            }
        }
    }
}
