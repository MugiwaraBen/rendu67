package controler

import MainFlip7
import iut.info1.flip7.Flip7
import iut.info1.flip7.etats.EtatPartie
import javafx.event.ActionEvent
import javafx.scene.Parent
import javafx.scene.control.Button
import javafx.scene.layout.StackPane
import utility.Joueur
import CreateListCartes
import vue.VueJeu

class ControllerNavigation(main: MainFlip7) : BaseController<ActionEvent>(main){

    override fun handle(event: ActionEvent?) {

        val source = event?.source

        if (source is Button){

            when (source.userData as? String){

                "GoGame" -> {
                    navigateToJeu()
                }

                "GoGameStart" -> {
                    val mdl = main.modelGameSetting

                    // Reinitialisation du flip7
                    main.flip7 = Flip7(
                        mdl.getPlayerList().size,
                        mdl.getPlayerList(),
                        CreateListCartes(),
                        scoreFinPartie = mdl.getEndScore()
                    )

                    // Reinitialisation de la vue jeu
                    main.vueJeu = VueJeu(mdl.getPlayerList())

                    main.controllerGameStop = GameStopController(main.vueJeu, main.flip7, main)
                    main.controllerGamePick = GamePickController(main.vueJeu, main.flip7, main)
                    main.controllerGameBot = GameBotPlayController(main.vueJeu, main.flip7, main)

                    main.vueJeu.applyEventToButton(main.vueJeu.stop, main.controllerGameStop)
                    main.vueJeu.applyBotEvent(main.controllerGameBot)
                    main.vueJeu.applyEventToPick(main.controllerGamePick)
                    main.vueJeu.onKeyPressed = GamePauseController(main.vueJeu,main)
                    main.vueJeu.applyEventToButton(main.vueJeu.regles, this)


                    navigateToJeu()
                }

                "GoGameSetting" -> {
                    navigateToParametreJeu()
                }

                "GoAccueil"->{
                    navigateToAccueil()
                }

                "GoCredit" -> {
                    navigateToCredit()
                }

                "GoRule" -> {
                    main.vueJeu.transition.pause()
                    navigateToRule()
                }
            }
        }
    }


    fun navigateToAccueil(){

        // Pour que le bouton return de la vue regle rammene a l'accueil
        main.vueRegle.buttonReturn.userData = "GoAccueil"

        val vue = main.vuePrincipale
        navigateTo(vue)
    }

    fun navigateToJeu(){

        // Pour que le bouton return de la vue regle rammene au jeu
        main.vueRegle.buttonReturn.userData = "GoGame"

        val vue = main.vueJeu

        // Verif si y'a encore le HUD (Sinon ca foire, faut pas qu'yait de parents)
        if (vue.parent is StackPane) {
            (vue.parent as StackPane).children.remove(vue)
        }

        val flip7 = main.flip7

        if (flip7.etatPartie == EtatPartie.NOUVELLE_MANCHE) {
            flip7.nouvelleManche()
        }

        vue.update(flip7.joueurCourant, flip7.joueurs[flip7.joueurCourant] is Joueur, flip7.main,flip7.taillePioche, flip7.defausse, flip7.score)

        navigateTo(vue)
    }
    fun navigateToParametreJeu(){
        val vue = main.vueGameSetting
        navigateTo(vue)
    }

    fun navigateToCredit(){
        val vue = main.vueCredit
        navigateTo(vue)
    }

    fun navigateToRule(){
        val vue = main.vueRegle
        navigateTo(vue)
    }

    fun navigateTo(vue : Parent){
        stage.scene.root = vue
    }

}