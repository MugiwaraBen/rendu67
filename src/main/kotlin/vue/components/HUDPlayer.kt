package vue.components


import MainFlip7
import controler.ControllerGameSetting
import controler.ControllerGameSettingDelete
import javafx.geometry.Pos
import javafx.scene.control.Button
import javafx.scene.control.TextField
import javafx.scene.layout.BorderPane
import javafx.scene.layout.HBox
import javafx.scene.layout.VBox

class HUDPlayer(controllerGameSetting : ControllerGameSetting,controllerGameSettingDelete:ControllerGameSettingDelete, text : String, index : Int) : BorderPane()  {

    val textElement = TextField(text)
    val buttonRemove = Button("✖")
    val vBoxCenter = VBox(buttonRemove)
    val rightHBox = HBox(textElement, vBoxCenter)




    init {

        this.stylesheets.add(javaClass.getResource("/style/styleGameSetting.css")?.toExternalForm())


        buttonRemove.userData = index
        buttonRemove.onAction = controllerGameSettingDelete


        buttonRemove.alignment = Pos.CENTER
        vBoxCenter.alignment = Pos.CENTER

        textElement.styleClass.add("text-fill")
        textElement.style = "-fx-background-color: rgba(0 ,0 ,0 ,0);"
        textElement.prefHeight = 100.0
        textElement.prefWidth = 550.0
        textElement.isFocusTraversable = false


        textElement.textProperty().addListener { _, oldValue, newValue ->
            if (newValue.length > 20 || newValue.isEmpty()) {
                textElement.text = oldValue
            }else{
                controllerGameSetting.updatePlayerName(index, newValue)
            }
        }

        rightHBox.styleClass.add("hBox-button-remove")

        this.prefHeight = 100.0
        this.center= rightHBox
    }
}