package game.userinterface

import ecs.EventListener
import game.PLAYER_ENTITY
import game.components.Health
import generated.health
import javafx.beans.property.Property
import javafx.beans.property.SimpleStringProperty
import javafx.scene.control.ProgressBar
import javafx.scene.layout.HBox
import javafx.scene.paint.Color
import javafx.scene.text.Font
import javafx.scene.text.FontWeight
import tornadofx.*

class PlayerHealth : View() {
    private val healthBar: ProgressBar = ProgressBar(1.0)
    private val healthLabel: Property<String> = SimpleStringProperty("${PLAYER_ENTITY.health.value} / ${PLAYER_ENTITY.health.maxValue}")

    init {
        Health.onDamageReceived += EventListener(filter = { args -> args.entity == PLAYER_ENTITY }) { args ->
            val health = args.entity.health
            val percentage = health.value.toDouble() / health.maxValue.toDouble()

            healthBar.progress = if (percentage > 0 ) percentage else 0.0
            runLater {
                healthLabel.value = "${health.value} / ${health.maxValue}"
            }
        }
    }

    override val root = HBox(8.0, healthBar, label(healthLabel) {
        font = Font.font("Terminal", FontWeight.BOLD, 12.0)
        textFill = Color.WHITE
    })
}
