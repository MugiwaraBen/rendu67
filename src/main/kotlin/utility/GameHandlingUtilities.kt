package utility

import iut.info1.flip7.Flip7
import iut.info1.flip7.cartes.Carte
import iut.info1.flip7.cartes.Carte2ndeChance
import iut.info1.flip7.cartes.Carte3aLaSuite
import iut.info1.flip7.cartes.CarteStop
import iut.info1.flip7.etats.EtatJoueur
import iut.info1.flip7.etats.EtatPartie
import javafx.scene.control.Alert
import javafx.scene.control.ButtonBar
import javafx.scene.control.ButtonType
import javafx.scene.control.ChoiceDialog
import vue.VueJeu
import kotlin.collections.get
import kotlin.random.Random
import MainFlip7
import javafx.scene.layout.StackPane
import vue.components.HUDGame

open class GameHandlingUtilities(private val flip7 : Flip7, private val mainApp : MainFlip7) {

    fun switchToEndRoundScreen(vueJeu: VueJeu) {
        flip7.scoreManche()
        var text : String = ""

        // Fabrique liste moifiabl
        val scoreTriTemp = flip7.score
        val scoreTri = arrayListOf<Int>()
        for (i in 0 until scoreTriTemp.size) {
            scoreTri.add(scoreTriTemp[i]!!)
        }

        // Algo tri selection ?
        for (i in 0 until  scoreTri.size) {

            var max = i
            for (j in i until scoreTri.size) {
                if (scoreTri[j] > scoreTri[max]) {
                    max = j
                }
            }
            val temp = scoreTri[i]
            scoreTri[i] = scoreTri[max]
            scoreTri[max] = temp
        }

        // Map de Score à id
        val score2id = hashMapOf<Int, Int>()
        for ((k,v) in flip7.score) {
            score2id[v] = k
        }

        for (i in 0 until scoreTri.size) {
            text += "${flip7.joueurs[score2id[scoreTri[i]]!!].donneNom()}\t:\t${scoreTri[i]};"
        }

        var title = ""

        if (flip7.etatPartie == EtatPartie.PARTIE_TERMINEE) {
            title="Partie fini"
        } else {
            title="Manche fini"
        }
        val vueManche = HUDGame(mainApp,title,"Les scores :;$text")

        if (flip7.etatPartie == EtatPartie.PARTIE_TERMINEE) {
            vueManche.buttonContinue.text = "Retour aux paramètres"
            vueManche.buttonContinue.userData = "GoGameSetting"
        }


        mainApp.primaryStage.scene.root = StackPane(vueJeu,vueManche)
    }



    fun botSelectBaseAction() : Carte?{
        val act = Random.nextInt(0,5)
        if (act == 1) {
            flip7.joueurCourantDitStop()
            return null
        } else {
            return flip7.joueurCourantPiocheUneCarte()
        }
    }

    fun botSelectTarget(carte: Carte) : List<Carte>?{
        val listPossible = arrayListOf<Int>()

        for (i in 0 until flip7.nbJoueurs) {
            if (flip7.etatJoueur[i] == EtatJoueur.JOUE_ENCORE) {
                listPossible.add(i)
            }
        }

        val act = Random.nextInt(0,listPossible.size)

        if (carte is Carte3aLaSuite){
            return flip7.joueurCourantCible3aLaSuite(carte, listPossible[act])
        } else if (carte is CarteStop) {
            flip7.joueurCourantCibleStop(carte, listPossible[act])
        }
        return null
    }

    fun playerSelectTarget(carte: Carte) : List<Carte>? {

        val listPossible = arrayListOf<Int>()

        // On prend les joueurs en jeu
        for (i in 0 until flip7.nbJoueurs) {
            if (flip7.etatJoueur[i] == EtatJoueur.JOUE_ENCORE) {
                listPossible.add(i)
            }
        }

        // 2 Listes pour les boutons du dialog
        val ids = arrayListOf<Int>()
        val names = arrayListOf<String>()
        for (i in listPossible) {
            ids.add(i)
            names.add(flip7.joueurs[i].donneNom())
        }

        val result = dialoging(carte, names, ids)

        if (carte is Carte3aLaSuite){
            return flip7.joueurCourantCible3aLaSuite(carte, result)
        } else if (carte is CarteStop) {
            flip7.joueurCourantCibleStop(carte, result)
        }

        return null
    }

    fun isRoundFinished() : Boolean {
        return flip7.etatPartie == EtatPartie.MANCHE_TERMINEE
    }

    fun dialoging(carte : Carte, names : List<String>, ids : List<Int>) : Int{

        val dialog = Alert(Alert.AlertType.CONFIRMATION)
        dialog.title="Choix"
        dialog.buttonTypes.removeAll(dialog.buttonTypes)

        for (i in 0 until names.size) {
            val button = ButtonType(names[i], )
            dialog.buttonTypes.add(button)
        }

        if (carte is Carte3aLaSuite) {
            dialog.headerText = "A qui donner 3 cartes ?"
        } else if (carte is CarteStop) {
            dialog.headerText = "Qui arrêter ?"
        }

        dialog.showAndWait()
        return ids[dialog.buttonTypes.indexOf(dialog.result)]
    }

    fun adequateGameUpdate(vueJeu: VueJeu) {
        if (flip7.etatPartie == EtatPartie.ATTENTE_CHOIX_JOUEUR) {

            vueJeu.update(
                flip7.joueurCourant,
                flip7.joueurs[flip7.joueurCourant] is Joueur,
                flip7.main,
                flip7.taillePioche,
                flip7.defausse,
                flip7.score
            )
        } else {
            vueJeu.updateEndRound(
                flip7.main,
                flip7.taillePioche,
                flip7.defausse,
                flip7.score
            )

            switchToEndRoundScreen(vueJeu)

        }
    }

}