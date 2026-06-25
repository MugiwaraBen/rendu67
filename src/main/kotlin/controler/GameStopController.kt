package controler

import MainFlip7
import iut.info1.flip7.Flip7
import iut.info1.flip7.cartes.CarteStop
import iut.info1.flip7.etats.EtatPartie
import javafx.event.ActionEvent
import javafx.event.EventHandler
import utility.GameHandlingUtilities
import vue.VueJeu

class GameStopController(private val vueJeu : VueJeu, private val flip7 : Flip7, private val mainFlip7: MainFlip7) : EventHandler<ActionEvent>, GameHandlingUtilities(flip7, mainFlip7) {
    override fun handle(event: ActionEvent?) {

        flip7.joueurCourantDitStop()

        adequateGameUpdate(vueJeu)
    }
}