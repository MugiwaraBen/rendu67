package controler

import utility.Joueur
import MainFlip7
import javafx.event.ActionEvent
import javafx.event.EventHandler
import javafx.scene.Scene
import javafx.scene.control.Button
import javafx.scene.input.KeyCode
import javafx.scene.input.KeyEvent
import javafx.stage.Stage

class ControllerGameSettingPlusMinus(private val main: MainFlip7) : EventHandler<ActionEvent>, ControllerGameSetting(main) {

    private var isReadForKeyboard = false

    override fun handle(event: ActionEvent) {

        val model = main.modelGameSetting
        val source = event.source

        if (source is Button){
            when (source.userData ){

                "plus" -> {
                    model.plus1()
                }
                "minus" -> {
                    model.minus1()
                }
            }
            updateVueEndScore()
        }
    }
}


