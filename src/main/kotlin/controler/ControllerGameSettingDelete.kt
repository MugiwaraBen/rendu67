package controler

import utility.Joueur
import MainFlip7
import javafx.event.ActionEvent
import javafx.event.EventHandler
import javafx.scene.control.Button
import model.ModelGameSetting
import vue.VueGameSetting

class ControllerGameSettingDelete(private val main: MainFlip7) : EventHandler<ActionEvent>, ControllerGameSetting(main) {
    override fun handle(event: ActionEvent) {

        val model = main.modelGameSetting
        val source = event.source

        if (source is Button) {
            val index = source.userData as Int
            model.removePlayer(index)
        }
        updatePlayerList()
    }
}