package controler


import MainFlip7
import javafx.application.Platform
import javafx.event.ActionEvent
import javafx.event.EventHandler
import javafx.scene.control.Button
import vue.VueGameSetting
import vue.components.HUDPlayer

open class ControllerGameSetting(private val main: MainFlip7) {

    val model = main.modelGameSetting
    private val vue: VueGameSetting by lazy {
        main.vueGameSetting
    }


    fun updatePlayerName(index: Int, newName: String) {
        model.changeNameWithIndex(index, newName)
    }
    fun updateEndScore(number: Int) {
        model.changeEndScore(number)
    }
    fun updateVueEndScore() {
        vue.updateEndScore(model.getEndScore())
    }
    fun updatePlayerList(){
        vue.updatePlayerList(model.getPlayerList())
    }
}