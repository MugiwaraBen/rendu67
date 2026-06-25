package utility

import javafx.geometry.Pos
import javafx.scene.image.Image
import javafx.scene.image.ImageView
import javafx.scene.layout.Border
import javafx.scene.layout.BorderStroke
import javafx.scene.layout.BorderStrokeStyle
import javafx.scene.layout.BorderWidths
import javafx.scene.layout.CornerRadii
import javafx.scene.layout.StackPane
import javafx.scene.layout.TilePane
import javafx.scene.paint.Color

class OutlinedImage(url : String, scaleX : Double = 1.0, scaleY: Double = 1.0, width : Double = 8.0) : TilePane() {
    init {
        this.prefColumns=1
        val i = ImageView(Image(url))
        i.fitHeight = i.image.height * scaleY
        i.fitWidth = i.image.width * scaleX
        val s = StackPane(i)
        this.children.add(s)
        this.alignment= Pos.CENTER

        s.border = Border(BorderStroke(Color.WHITE, BorderStrokeStyle.SOLID, CornerRadii(width/2.0), BorderWidths(width)))

    }
}