package vue

import MainFlip7
import controler.ControllerGameSetting
import controler.ControllerGameSettingDelete
import iut.info1.flip7.IJoueur
import javafx.application.Platform
import javafx.event.ActionEvent
import javafx.event.EventHandler
import javafx.geometry.Insets
import javafx.geometry.Orientation
import javafx.geometry.Pos
import javafx.scene.control.Button
import javafx.scene.control.Separator
import javafx.scene.control.TextField
import javafx.scene.layout.BorderPane
import javafx.scene.layout.HBox
import javafx.scene.layout.VBox
import javafx.scene.text.Text
import vue.components.PageTitle
import vue.components.HUDPlayer

class VueGameSetting : BorderPane() {

    val hBox = HBox()
    val vBoxLeft = VBox()
    val vBoxPlayerList = VBox()
    val vBoxRight = VBox()

    val buttonReturn = Button("Retour")

    val leftText = Text("Joueur dans la partie")
    val buttonAddPlayer = Button("Ajouté un joueur")
    val buttonAddBot = Button("Ajouté un Bot")
    val leftHBoxButton = HBox(buttonAddPlayer, buttonAddBot)

    val rightText = Text("Point de fin")
    val textField = TextField()
    val buttonPlus = Button("+")
    val buttonMinus = Button("-")
    val rightVBoxButton = VBox(buttonPlus, buttonMinus)
    val hBoxPoint = HBox(textField, rightVBoxButton)
    val buttonStartGame = Button("Commencer")
    lateinit var controllerGameSetting: ControllerGameSetting
    lateinit var controllerGameSettingDelete: ControllerGameSettingDelete


    init {

        //======style======//
        this.styleClass.add("main-color")
        this.stylesheets.add(javaClass.getResource("/style/styleGameSetting.css")?.toExternalForm())

        leftHBoxButton.styleClass.add("text-fill")
        leftText.styleClass.add("text-fill")
        vBoxPlayerList.styleClass.add("vBox-player-fill")


        rightText.styleClass.add("text-fill")
        textField.styleClass.add("text-fill")


        //======main HBox style======//
        hBox.alignment = Pos.CENTER
        hBox.spacing = 100.0


        //======vBox left style======//
        vBoxLeft.alignment = Pos.CENTER
        vBoxLeft.prefWidth = 600.0
        vBoxLeft.spacing = 50.0


        //======vBox right style======//
        vBoxRight.alignment = Pos.CENTER
        vBoxRight.prefWidth = 600.0
        vBoxRight.spacing = 200.0


        //======vBox liste joueur======//
        vBoxPlayerList.prefHeight = 400.0
        vBoxPlayerList.prefWidth = 600.0


        //======bouton ajout joueur======//
        leftHBoxButton.prefHeight = 100.0
        leftHBoxButton.prefWidth = Double.MAX_VALUE

        buttonAddPlayer.userData = "addPlayer"
        buttonAddBot.userData = "addBot"


        buttonAddPlayer.prefWidth = 300.0
        buttonAddPlayer.prefHeight = 100.0
        buttonAddBot.prefWidth = 300.0
        buttonAddBot.prefHeight = 100.0


        //======bouton retour======//
        buttonReturn.userData = "GoAccueil"
        buttonReturn.scaleX = 2.0
        buttonReturn.scaleY = 2.0
        setAlignment(buttonReturn, Pos.CENTER)
        setMargin(buttonReturn, Insets(0.0, 0.0, 100.0, 0.0))


        //======bouton plus/minus======//
        hBoxPoint.alignment = Pos.CENTER

        textField.prefWidth = 400.0
        textField.prefHeight = 80.0

        buttonPlus.prefWidth = 40.0
        buttonMinus.prefWidth = 40.0
        buttonPlus.prefHeight = 40.0
        buttonMinus.prefHeight = 40.0

        buttonPlus.userData = "plus"
        buttonMinus.userData = "minus"

        rightVBoxButton.alignment = Pos.CENTER




        //======bouton commencer======//
        buttonStartGame.userData = "GoGameStart"
        buttonStartGame.scaleX = 2.0
        buttonStartGame.scaleY = 2.0


        //======vBox left======//
        vBoxLeft.children.addAll(leftText, vBoxPlayerList)


        //======sparateur======//
        val separator = Separator().apply {
            orientation = Orientation.VERTICAL
        }


        //======vBox right======//
        vBoxRight.children.addAll(rightText, hBoxPoint, buttonStartGame)


        //======hBox main======//
        hBox.children.addAll(vBoxLeft, separator, vBoxRight)
        setMargin(hBox, Insets(0.0, 0.0, 100.0, 0.0))


        //======addListener======//
        textField.textProperty().addListener { _, oldValue, newValue ->
            if ((newValue.toIntOrNull()) == null || newValue.toInt() <= 0) {
                textField.text = oldValue
            } else {
                textField.text = newValue
                controllerGameSetting.updateEndScore(newValue.toInt())
            }
        }


        this.top = PageTitle("Parametre de partie")
        this.center = hBox
        this.bottom = buttonReturn
    }


    fun updatePlayerList(player: List<IJoueur>) {
        vBoxPlayerList.children.clear()
        for (element in player) {
            vBoxPlayerList.children.add(HUDPlayer(controllerGameSetting, controllerGameSettingDelete, element.donneNom(), vBoxPlayerList.children.size))
        }
        if (vBoxPlayerList.children.size < 4) {
            vBoxPlayerList.children.add(leftHBoxButton)
        }
    }

    fun updateEndScore(number: Int) {
        textField.text = number.toString()
    }

    fun applyEventToButton(but: Button, ev : EventHandler<ActionEvent>){
        but.onAction=ev
    }

    fun addControllerHUD(controllerGameSetting : ControllerGameSetting,controllerGameSettingDelete:ControllerGameSettingDelete){
        this.controllerGameSetting = controllerGameSetting
        this.controllerGameSettingDelete = controllerGameSettingDelete
    }

}