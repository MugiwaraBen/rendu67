package controler

import MainFlip7
import iut.info1.flip7.Flip7
import iut.info1.flip7.cartes.Carte2ndeChance
import iut.info1.flip7.cartes.CarteSpeciale
import iut.info1.flip7.etats.EtatPartie
import javafx.event.ActionEvent
import javafx.event.EventHandler
import javafx.scene.input.MouseButton
import javafx.scene.input.MouseEvent
import utility.GameHandlingUtilities
import vue.VueJeu

class GamePickController(private val vueJeu: VueJeu, private val flip7: Flip7, private val mainFlip7: MainFlip7) : EventHandler<MouseEvent>, GameHandlingUtilities(flip7, mainFlip7) {

    override fun handle(event: MouseEvent) {

        if (event.button == MouseButton.PRIMARY) {
            vueJeu.enablePile(false)

            val carte = flip7.joueurCourantPiocheUneCarte()

            if (flip7.etatPartie == EtatPartie.ATTENTE_CIBLE_3SUITE
                || flip7.etatPartie == EtatPartie.ATTENTE_CIBLE_STOP) {

                val list = playerSelectTarget(carte)
            }

            adequateGameUpdate(vueJeu)
        }
    }
}