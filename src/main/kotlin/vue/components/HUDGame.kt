package vue.components

import MainFlip7
import javafx.geometry.Insets
import javafx.scene.layout.BorderPane
import javafx.scene.layout.StackPane
import javafx.scene.layout.VBox
import javafx.geometry.Pos
import javafx.scene.text.Text
import javafx.scene.text.TextAlignment
import javafx.scene.control.Button
import javafx.scene.layout.HBox

class HUDGame(private val main : MainFlip7, private val title: String = "", private val top: String = "") : StackPane() {

    private val background = BorderPane()
    private val hud = VBox()
    private val titleText = Text(title)

    val buttonContinue = Button("Continuer")
    val buttonLeave = Button("Quitter")

    init {
        val vBoxTop = giveTop(updateTop(top))


        //======styles======//
        background.style = "-fx-background-color: rgba(0, 0, 0, .8);"
        hud.style = "-fx-background-color: rgb(255, 255, 255);"

        titleText.styleClass.add("title-fill-black")
        titleText.textAlignment = TextAlignment.CENTER
        VBox.setMargin(titleText, Insets(0.0, 0.0, 50.0, 0.0))


        background.prefWidth = 1080.0
        background.prefHeight = 1920.0

        hud.maxWidth = 500.0
        hud.maxHeight = 500.0
        hud.spacing = 20.0
        hud.alignment = Pos.CENTER

        this.prefWidth = 1080.0
        this.prefHeight = 1920.0


        //=======style bouton pause======//
        buttonContinue.scaleX = 1.0
        buttonContinue.scaleY = 1.0

        buttonLeave.scaleX = 1.0
        buttonLeave.scaleY = 1.0


        //======bouton event======//
        buttonContinue.userData = "GoGame"
        buttonLeave.userData = "GoAccueil"

        buttonLeave.onAction = main.controllerNavigation
        buttonContinue.onAction = main.controllerNavigation


        //======vbox pause======//
        val buttonBox = HBox()
        buttonBox.spacing = 100.0
        buttonBox.alignment = Pos.CENTER
        buttonBox.children.addAll(buttonContinue, buttonLeave)

        //======assemblage======//
        hud.children.add(titleText)

        hud.children.add(vBoxTop)
        hud.children.add(buttonBox)

        StackPane.setAlignment(hud, Pos.CENTER)
        this.children.addAll(background, hud)
    }


    fun updateTop(text : String) : List<Text> {
        val topListText = mutableListOf<Text>()
        var textTop = ""
        var textSize = 40

        for (i in text){
             if (i.toString() == ";"){
                 textSize -= topListText.size * 3
                 val t = Text(textTop)
                 t.style = "-fx-fill: black; -fx-font-size: $textSize;"
                 topListText.add(t)
                 textTop = ""
                 continue
             }
            textTop += i
        }
        return topListText.toList()
    }

    fun giveTop(list : List<Text>) : VBox{
        val top = VBox()
        top.alignment = Pos.CENTER
        top.spacing = 20.0

        for (t in list){
            top.children.add(t)
        }

        return top
    }


}
