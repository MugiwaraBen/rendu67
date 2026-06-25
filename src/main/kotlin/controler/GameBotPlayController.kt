package controler

import iut.info1.flip7.Flip7
import iut.info1.flip7.cartes.CarteSpeciale
import iut.info1.flip7.cartes.Carte
import iut.info1.flip7.cartes.Carte2ndeChance
import iut.info1.flip7.cartes.Carte3aLaSuite
import iut.info1.flip7.cartes.CarteStop
import iut.info1.flip7.etats.EtatJoueur
import iut.info1.flip7.etats.EtatPartie
import javafx.event.ActionEvent
import javafx.event.Event
import javafx.event.EventHandler
import utility.GameHandlingUtilities
import utility.Joueur
import utility.JoueurBot
import vue.VueJeu
import MainFlip7

class GameBotPlayController(private val vueJeu: VueJeu, private val flip7: Flip7, private val mainFlip7: MainFlip7) : EventHandler<ActionEvent>, GameHandlingUtilities(flip7, mainFlip7){
    override fun handle(event: ActionEvent) {


        if (flip7.joueurs[flip7.joueurCourant] is JoueurBot) {

            var carte : Carte? = null

            if (flip7.main[flip7.joueurCourant]!!.isEmpty()) {
                carte = flip7.joueurCourantPiocheUneCarte()
            } else {
                carte = botSelectBaseAction()
            }


            if (carte != null
                && (flip7.etatPartie == EtatPartie.ATTENTE_CIBLE_3SUITE
                    || flip7.etatPartie == EtatPartie.ATTENTE_CIBLE_STOP)) {

                val list = botSelectTarget(carte)
            }

            adequateGameUpdate(vueJeu)
        }
    }

}