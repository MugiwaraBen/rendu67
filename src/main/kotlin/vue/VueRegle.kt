package vue

import javafx.event.ActionEvent
import javafx.event.EventHandler
import javafx.geometry.Insets
import javafx.geometry.Pos
import javafx.scene.control.Button
import javafx.scene.control.ScrollPane
import javafx.scene.layout.BorderPane
import javafx.scene.layout.VBox
import javafx.scene.text.Text
import vue.components.PageTitle

class VueRegle : BorderPane() {

    val buttonReturn = Button("Retour")
    val vBoxRegles = VBox()

    init {
        this.styleClass.add("main-color")



        // bouton retour
        buttonReturn.userData = "GoAccueil"
        buttonReturn.scaleX = 2.0
        buttonReturn.scaleY = 2.0
        BorderPane.setAlignment(buttonReturn, Pos.CENTER)
        BorderPane.setMargin(buttonReturn, Insets(0.0, 0.0, 100.0, 0.0))

        //  règles
        val but = Text(
            "But du jeu : atteindre le score cible fixé en début de partie (entre 50 et 200 points)."
        )
        but.styleClass.add("text-fill")
        but.wrappingWidth = 700.0

        val tour = Text(
            "À son tour, un joueur choisit soit de piocher une carte, soit de dire Stop. " +
                    "S'il obtient deux cartes numérotées identiques, il saute et perd les points de la manche."
        )
        tour.styleClass.add("text-fill")
        tour.wrappingWidth = 700.0

        val cartesNumeriques = Text(
            "Les cartes numérotées rapportent leur valeur en points. " +
                    "Plus un joueur accumule de cartes différentes, plus son score augmente."
        )
        cartesNumeriques.styleClass.add("text-fill")
        cartesNumeriques.wrappingWidth = 700.0

        val cartesSpeciales = Text(
            "Cartes spéciales :\n" +
                    "• Stop : force un joueur ciblé à arrêter son tour.\n" +
                    "• 3 à la suite : force un joueur ciblé à piocher trois cartes.\n" +
                    "• Seconde Chance : permet d'annuler un doublon et d'éviter un saut."
        )
        cartesSpeciales.styleClass.add("text-fill")
        cartesSpeciales.wrappingWidth = 700.0

        val bonus = Text(
            "Cartes bonus :\n" +
                    "• Bonus + : ajoute des points supplémentaires.\n" +
                    "• Bonus x2 : double la valeur des cartes numérotées."
        )
        bonus.styleClass.add("text-fill")
        bonus.wrappingWidth = 700.0

        val manche = Text(
            "Fin de manche : lorsque tous les joueurs ont dit Stop ou ont sauté, " +
                    "les points des joueurs arrêtés sont ajoutés à leur score total."
        )
        manche.styleClass.add("text-fill")
        manche.wrappingWidth = 700.0

        val partie = Text(
            "Fin de partie : le premier joueur atteignant le score cible remporte la partie."
        )
        partie.styleClass.add("text-fill")
        partie.wrappingWidth = 700.0

        vBoxRegles.children.addAll(but, tour, cartesNumeriques, cartesSpeciales, bonus,manche,partie)
        vBoxRegles.alignment = Pos.CENTER
        vBoxRegles.spacing = 20.0
        vBoxRegles.padding = Insets(40.0)
        vBoxRegles.style = "-fx-background-color : #999999;"

        val scrollPane = ScrollPane(vBoxRegles)
        scrollPane.isFitToWidth = true
        scrollPane.styleClass.add("main-color")
        scrollPane.style = "-fx-background-color : #999999;"

        this.top = PageTitle("Règles du jeu")
        this.center = scrollPane
        this.bottom = buttonReturn
    }

    fun applyEventToButton(but: Button, event: EventHandler<ActionEvent>) {
        but.onAction = event
    }
}