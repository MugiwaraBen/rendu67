package vue


import iut.info1.flip7.IJoueur
import iut.info1.flip7.cartes.Carte
import iut.info1.flip7.cartes.Carte2ndeChance
import iut.info1.flip7.cartes.CarteBonusMultiplie
import iut.info1.flip7.cartes.CarteBonusPlus
import iut.info1.flip7.cartes.CarteNum
import iut.info1.flip7.cartes.CarteStop
import javafx.animation.ScaleTransition
import javafx.event.ActionEvent
import javafx.event.Event
import javafx.event.EventHandler
import javafx.geometry.Insets
import javafx.geometry.Pos
import javafx.scene.control.Button
import javafx.scene.control.Label
import javafx.scene.input.MouseEvent
import javafx.scene.layout.BorderPane
import javafx.scene.layout.HBox
import javafx.scene.layout.StackPane
import javafx.scene.layout.TilePane
import javafx.scene.layout.VBox
import javafx.scene.paint.Color
import javafx.scene.text.Font
import javafx.scene.text.FontWeight
import javafx.util.Duration
import utility.Joueur
import utility.OutlinedImage


class VueJeu(private var listJoueurs : List<IJoueur>) : BorderPane() {
    private val CARD_SIZE = 0.16
    val joueurs : Array<TilePane?> = arrayOfNulls(listJoueurs.size)
    val labelJoueur : Array<Label?> = arrayOfNulls(listJoueurs.size)
    val mains : Array<ArrayList<OutlinedImage>> = arrayOf(arrayListOf(),arrayListOf(),arrayListOf(),arrayListOf())

    var defausseAffiche = StackPane(OutlinedImage("/cartes/Empty.png",CARD_SIZE+0.04,CARD_SIZE+0.04, 0.0))
    val selectablePick = OutlinedImage("/cartes/Empty.png",CARD_SIZE+0.04,CARD_SIZE+0.04, 0.0)
    val piocheAffiche = StackPane(selectablePick)

    val regles = Button("Règles du jeu")
    val stop = Button("Stop")

    val transition = ScaleTransition(Duration.seconds(1.0), this)

    init {

        //*************************
        transition.fromX=1.0
        transition.fromY=1.0
        transition.fromZ=1.0

        transition.toX=1.0
        transition.toY=1.0
        transition.toZ=1.0
        // On s'assure que la transition ne change pas l'ecran
        // La transition permet de faire jouer les bots
        // La pratique est douteuse mais j'aime bien

        this.styleClass.add("main-color")
        this.stylesheets.add(javaClass.getResource("/style/styleJeu.css")?.toExternalForm())

        // Grossissement des boutons
        stop.scaleY= 2.0
        stop.scaleX= 2.0

        regles.scaleY= 2.0
        regles.scaleX= 2.0

        // Navigation du boutton regles
        regles.userData = "GoRule"

        if (listJoueurs.size in 2..4) {
            for (id in 0 until listJoueurs.size) {

                // Initialisation zone à cartes
                joueurs[id] = TilePane()
                joueurs[id]?.prefColumns=8
                joueurs[id]?.maxWidth = 12*400*CARD_SIZE // Pour 8 Carte (12 mais faut prendre en compte les bordures et trou)
                joueurs[id]?.hgap=4.0
                joueurs[id]?.vgap=4.0

                joueurs[id]?.alignment=Pos.CENTER
                joueurs[id]?.padding= Insets(10.0)

                // Initialisation label de score et de nom
                labelJoueur[id] = Label("${listJoueurs[id].donneNom()}")
                labelJoueur[id]?.styleClass?.add("labelJoueur")
                labelJoueur[id]?.textFill = Color.ORANGE
                labelJoueur[id]?.font = Font.font("Arial", FontWeight.EXTRA_BOLD,16.0)

            }
            // Style spécial pour le joueur 0
            joueurs[0]?.styleClass?.add("joueur")

            val hBox = HBox(piocheAffiche,defausseAffiche)
            hBox.alignment=Pos.CENTER
            hBox.spacing = 100.0
            this.center= hBox

            // Placement de la zone du joueur 0 et do son label joueur associé
            val stack = StackPane(joueurs[0], labelJoueur[0])
            stack.alignment = Pos.TOP_CENTER
            stack.padding= Insets(50.0,0.0,20.0,0.0)
            labelJoueur[0]?.translateY = -50.0

            // Ecart entre bouton et boite blanche
            val hBoxBottom = HBox(regles, stack,stop)
            HBox.setMargin(regles, Insets(0.0,200.0,0.0,200.0))
            HBox.setMargin(stop, Insets(0.0,200.0,0.0,200.0))
            hBoxBottom.alignment= Pos.CENTER
            this.bottom=hBoxBottom

            setPlayerLayout()

        } else {
            throw IllegalArgumentException("Le nombre de joueurs est invalide.")
        }
    }

    fun setPlayerLayout() {

        this.top=null
        this.left=null
        this.right=null

        when (listJoueurs.size) {
            2 -> {
                val vBox = VBox(joueurs[1], labelJoueur[1])
                vBox.alignment=Pos.CENTER
                this.top=vBox
            }
            3 -> {
                val vBox3 = VBox(joueurs[1], labelJoueur[1])
                vBox3.alignment=Pos.TOP_LEFT
                this.left=vBox3
                joueurs[1]?.rotate = -15.0

                vBox3.padding=Insets(100.0,25.0,.0,25.0)
                VBox.setMargin(labelJoueur[1],Insets(100.0,0.0,.0,.0))

                val vBox4 = VBox(joueurs[2], labelJoueur[2])
                vBox4.alignment=Pos.TOP_RIGHT
                this.right=vBox4
                joueurs[2]?.rotate = 15.0

                vBox4.padding=Insets(100.0,25.0,.0,25.0)
                VBox.setMargin(labelJoueur[2],Insets(100.0,0.0,.0,.0))


            }
            4 -> {
                val vBox2 = VBox(joueurs[2], labelJoueur[2])
                vBox2.alignment=Pos.CENTER
                this.top=vBox2

                val vBox3 = VBox(joueurs[1], labelJoueur[1])
                vBox3.alignment=Pos.CENTER
                this.left=vBox3

                val vBox4 = VBox(joueurs[3], labelJoueur[3])
                vBox4.alignment=Pos.CENTER
                this.right=vBox4

            }
        }
    }

    fun getCardUrl(carte : Carte) : String {

        //Peut être ca aurait pu être un when
        if (carte is CarteNum) {
            return "cartes/carteNum/${carte.valeur}.png"
        } else if (carte is CarteBonusMultiplie) {
            return "cartes/bonus/multiplie/Double.png"
        } else if (carte is CarteBonusPlus) {
            return "cartes/bonus/plus/+${carte.valeur}.png"
        } else if (carte is CarteStop) {
            return "cartes/speciale/Stop.png"
        } else if (carte is Carte2ndeChance) {
            return "cartes/speciale/2ndChance.png"
        } else {
            return "cartes/speciale/3aLaSuite.png"
        }
    }

    fun fillCardsAndPlayerLabels(hands: Map<Int, List<Carte?>>, score: Map<Int, Int>) {

        for (i in 0 until listJoueurs.size) {

            // On nettoye la main précedente..
            mains[i].removeAll(mains[i])

            // ..pour mieux la remplir
            for (idC2 in 0 until hands[i]!!.size) {

                val carte =hands[i]!![idC2]
                var url = getCardUrl(carte!!)

                mains[i].add(OutlinedImage(url, CARD_SIZE, CARD_SIZE))
            }
            if (mains[i].isEmpty()) {
                mains[i].add(OutlinedImage("cartes/Empty.png", CARD_SIZE, CARD_SIZE, 0.0))
            }

            // On supprime completement l'affichage précedent..
            joueurs[i]?.children?.removeAll(joueurs[i]?.children!!)

            // ..pour le remplir correctement
            for (idC in 0 until mains[i].size) {
                joueurs[i]?.children?.add(mains[i][idC])
            }

            labelJoueur[i]?.text = "${listJoueurs[i].donneNom()} \nScore : ${score[i]}"
        }
    }

    fun fillPioche(pioche : Int) {
        // On supprime tt la pioche sauf 1 élément (celui qui permet d'avoir le contour orange)
        while (piocheAffiche.children.size > 1) {
            piocheAffiche.children.remove(piocheAffiche.children[1])
        }

        // On ajoute des dos de carte en fonction du nombre de cartes dans la pioche
        // 3 est le nombre de cartes affichable max (donc le piocheAffiche à une taille max de 4)
        while (piocheAffiche.children.size < 4 && pioche + 1 > piocheAffiche.children.size) {
            piocheAffiche.children.add(OutlinedImage("/cartes/Back.png",CARD_SIZE+0.04,CARD_SIZE+0.04))
        }

        // Si ya 3 cartes faut que la 2nd cartes soit au milieu
        // Sinon c'est la première
        var offs = 0.0
        if (piocheAffiche.children.size == 4) {
            offs = 7.0
        }

        // On applique les decalages
        for (id in 1 until piocheAffiche.children.size){
            piocheAffiche.children[id].translateY = offs
            piocheAffiche.children[id].translateX = offs
            offs -=7.0
        }

        // Padding pour l'enfant qui montrera la bordure orange
        (selectablePick.children[0] as StackPane).padding = Insets(30.0)
    }

    fun fillDefausse(defausse : List<Carte?>) {

        //Fonctionnement relativement similaire à fillPioche

        this.defausseAffiche.children.removeAll(this.defausseAffiche.children)

        if (!defausse.isEmpty()) {

            var offs = 0.0
            if (piocheAffiche.children.size == 4) {
                offs = 7.0
            }

            var i = 0
            while (this.defausseAffiche.children.size < 3 && i < defausse.size) {

                val card = OutlinedImage(getCardUrl(defausse[defausse.size - 1 - i]!!),
                    CARD_SIZE+0.04,
                    CARD_SIZE+0.04)

                card.translateX = offs
                card.translateY = offs

                this.defausseAffiche.children.add(card)

                offs -=7.0
                i++
            }


        } else {
            this.defausseAffiche.children.add(
                OutlinedImage("/cartes/Empty.png",
                    CARD_SIZE+0.04,
                    CARD_SIZE+0.04,
                    0.0))
        }
    }

    fun setSelectedPlayer(baseId : Int) {
        for (iOff in 0 until listJoueurs.size) {
            joueurs[iOff]?.styleClass?.remove("selected")
        }

        if (baseId != -1) {
            if (!joueurs[baseId]?.styleClass?.contains("selected")!! && baseId != 0) {
                joueurs[baseId]?.styleClass?.add("selected")
            }
        }
    }

    fun activatePlayerInput(bool: Boolean, hand : List<Carte?>? = null) {

        if (bool) {
            enablePile(true)

            enableStopButton(true)
            if (hand.isNullOrEmpty()) {
                enableStopButton(false)
            }
        } else {
            enablePile(false)
            enableStopButton(false)
        }

    }

    fun update(baseId: Int, isPlayer: Boolean, hands: Map<Int, List<Carte?>>, pioche : Int, defausse : List<Carte?>, score : Map<Int, Int>) {

        fillCardsAndPlayerLabels(hands, score)
        fillPioche(pioche)
        fillDefausse(defausse)
        setSelectedPlayer(baseId)
        activatePlayerInput(isPlayer, hands[0])

        transition.playFromStart()

    }
    fun updateEndRound(hands: Map<Int, List<Carte?>>, pioche : Int, defausse : List<Carte?>, score : Map<Int, Int>) {
        fillCardsAndPlayerLabels(hands, score)
        fillPioche(pioche)
        fillDefausse(defausse)
        setSelectedPlayer(-1)
        activatePlayerInput(false)
    }


    fun enableStopButton(bool : Boolean) {
        this.stop.isDisable = !bool
        if (bool) {
            this.stop.styleClass.remove("disabled")
        } else if (!this.stop.styleClass.contains("disabled")){
            this.stop.styleClass.add("disabled")
        }
    }
    fun enablePile(bool : Boolean) {
        piocheAffiche.isDisable = !bool
        if (!bool) {
            selectablePick.children[0].styleClass.remove("pileSelectionable")
        } else if (!selectablePick.children[0].styleClass.contains("pileSelectionable")){
            selectablePick.children[0].styleClass.add("pileSelectionable")
        }
    }
    fun applyEventToButton(but: Button, ev : EventHandler<ActionEvent>){
        but.onAction=ev
    }
    fun applyBotEvent(ev: EventHandler<ActionEvent>) {
        transition.onFinished=ev
    }
    fun applyEventToPick(ev: EventHandler<MouseEvent>) {
        piocheAffiche.onMouseClicked = ev
    }
}