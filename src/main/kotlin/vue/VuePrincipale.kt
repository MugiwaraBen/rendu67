package vue

import javafx.application.Platform
import javafx.event.ActionEvent
import javafx.event.EventHandler
import javafx.geometry.Insets
import javafx.geometry.Pos
import javafx.scene.control.Button
import javafx.scene.layout.HBox
import javafx.scene.layout.Region
import javafx.scene.layout.VBox
import vue.components.PageTitle

class VuePrincipale : VBox() {

    val buttonStart = Button("Commencer une partie")

    val buttonQuit = Button("Quitter")
    val buttonRule = Button("Règles du jeu")
    val buttonCredit = Button("Crédit")


    init {

        this.alignment = Pos.TOP_CENTER
        this.styleClass.add("main-color")

        buttonStart.userData = "GoGameSetting"
        buttonCredit.userData = "GoCredit"
        buttonRule.userData = "GoRule"


        //bouton demmarer une parti
        buttonStart.scaleX = 5.0
        buttonStart.scaleY = 5.0

        //bouton quitter
        buttonQuit.scaleX = 2.0
        buttonQuit.scaleY = 2.0
        buttonQuit.onAction = EventHandler<ActionEvent>{Platform.exit()}


        //bouton régle
        buttonRule.scaleX = 2.0
        buttonRule.scaleY = 2.0


        //bouton Crédit
        buttonCredit.scaleX = 2.0
        buttonCredit.scaleY = 2.0


        val hBox = HBox()
        val spacer1 = Region()
        HBox.setHgrow(spacer1, javafx.scene.layout.Priority.ALWAYS)
        val spacer2 = Region()
        HBox.setHgrow(spacer2, javafx.scene.layout.Priority.ALWAYS)
        val spacer3 = Region()
        VBox.setVgrow(spacer3, javafx.scene.layout.Priority.ALWAYS)


        hBox.spacing = 100.0




        VBox.setMargin(buttonStart, Insets(150.0, 0.0, 0.0, 0.0))

        VBox.setMargin(hBox, Insets(0.0, 0.0, 100.0, 0.0))

        hBox.children.addAll(buttonRule, spacer1, buttonQuit, spacer2, buttonCredit)
        HBox.setMargin(buttonRule, Insets(0.0, 0.0, 0.0, 200.0))
        HBox.setMargin(buttonCredit, Insets(0.0, 200.0, 0.0, 0.0))



        this.spacing = 100.0

        this.children.addAll(PageTitle(), buttonStart, spacer3, hBox)


    }

    fun applyEventToButton(but: Button, ev : EventHandler<ActionEvent>){
        but.onAction=ev
    }
}