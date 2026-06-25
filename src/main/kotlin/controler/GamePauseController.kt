package controler

import MainFlip7
import javafx.event.EventHandler
import javafx.scene.input.KeyCode
import javafx.scene.input.KeyEvent
import javafx.scene.layout.StackPane
import utility.GameHandlingUtilities
import vue.VueJeu
import vue.components.HUDGame

class GamePauseController(private val vueJeu: VueJeu,private val mainFlip7: MainFlip7) : EventHandler<KeyEvent>{
    override fun handle(event: KeyEvent) {
        if (event.code == KeyCode.ESCAPE) {
            val overlay = HUDGame(mainFlip7,"Pause")

            mainFlip7.primaryStage.scene.root = StackPane(vueJeu,overlay)
            vueJeu.transition.pause()
        }
    }
}