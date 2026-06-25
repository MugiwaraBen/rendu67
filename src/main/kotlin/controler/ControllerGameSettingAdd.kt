package controler

import utility.Joueur
import MainFlip7
import javafx.event.ActionEvent
import javafx.event.EventHandler
import javafx.scene.control.Button
import utility.JoueurBot

class ControllerGameSettingAdd(private val main: MainFlip7) : EventHandler<ActionEvent>, ControllerGameSetting(main) {
    override fun handle(event: ActionEvent) {

        val model = main.modelGameSetting
        val source = event.source

        if (source is Button){
            when (source.userData ){

                "addPlayer" -> {
                    model.addNewPlayer(Joueur("Joueur ${model.getCountPlayer() + 1}"))
                }
                "addBot" -> {
                    model.addNewPlayer(JoueurBot("Bot ${model.getCountBot() + 1}")) //TODO
                }
            }
            updatePlayerList()

        }
    }
}