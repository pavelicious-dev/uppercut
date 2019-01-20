package game.util

import javafx.event.ActionEvent
import javafx.event.EventHandler
import javafx.scene.control.Button

class DisplayButton(val title: String, val action: EventHandler<ActionEvent>) : Button() {

    init {
        super.setMaxWidth(200.0)
        super.setText(title)
        super.setOnAction(action)
    }

}