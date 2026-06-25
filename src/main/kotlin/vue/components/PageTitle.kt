package vue.components

import javafx.geometry.Insets
import javafx.geometry.Pos
import javafx.scene.image.Image
import javafx.scene.image.ImageView
import javafx.scene.layout.BorderPane
import javafx.scene.layout.HBox
import javafx.scene.layout.VBox
import javafx.scene.text.Text
import javafx.scene.text.TextAlignment

class PageTitle(text : String = "") : BorderPane() {

    val image = Image(javaClass.getResource("/cartes/logo.png")?.toExternalForm())
    val imageView = ImageView(image)
    val title = Text(text).apply { styleClass.add("title-fill") }


    init {

        title.textAlignment = TextAlignment.CENTER

        if (title.text == ""){

            imageView.fitHeight = 300.0
            imageView.fitWidth = 300.0
            this.center = imageView
        }else{
            imageView.fitHeight = 200.0
            imageView.fitWidth = 200.0
            BorderPane.setMargin(imageView, Insets(50.0))

            this.left = imageView
            this.center = title

        }
    }

}