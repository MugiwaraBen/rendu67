package vue

import MainFlip7
import javafx.event.ActionEvent
import javafx.event.EventHandler
import javafx.geometry.Insets
import javafx.geometry.Orientation
import javafx.geometry.Pos
import javafx.scene.control.Button
import javafx.scene.control.Separator
import javafx.scene.layout.BorderPane
import javafx.scene.layout.HBox
import javafx.scene.layout.VBox
import javafx.scene.shape.Box
import javafx.scene.text.Text
import vue.components.PageTitle

class VueCredit : BorderPane() {

        val hBox = HBox()
        val vBoxName = VBox()
        val vBoxSubjectCredit = VBox()
        val vBoxSubject = VBox()

        val buttonReturn = Button("retour")

        init {
                this.styleClass.add("main-color")


                buttonReturn.userData = "GoAccueil"
                buttonReturn.scaleX = 2.0
                buttonReturn.scaleY = 2.0
                BorderPane.setAlignment(buttonReturn, Pos.CENTER)
                BorderPane.setMargin(buttonReturn, Insets(0.0, 0.0,100.0,0.0))

                hBox.alignment=Pos.CENTER
                hBox.spacing = 100.0

                // GAUCHE
                val ethanCapone = Text("• Ethan Capone").apply { styleClass.add("text-fill") }
                val myriamBendimerad = Text("• Myriam Bendimerad").apply { styleClass.add("text-fill") }
                val jessicaMinirita = Text("• Jessica Minirita tinde").apply { styleClass.add("text-fill") }
                val maheraRafiou = Text("• Mahéra Rafiou").apply { styleClass.add("text-fill") }
                val martinYans = Text("• Martin Yans").apply { styleClass.add("text-fill") }

                // DROITE
                val cartesCreees = Text("Cartes créées par Ethan Capone").apply { styleClass.add("text-fill") }
                val librairie = Text("Librairie créée par M.Lanoix").apply { styleClass.add("text-fill") }
                val sujetCreePar = Text("Sujet créé par").apply { styleClass.add("text-fill") }
                val mrLanoix = Text("• Mr.Lanoix").apply { styleClass.add("text-fill") }
                val mmJaquin = Text("• Mme.Jaquin").apply { styleClass.add("text-fill") }
                val etMrMottu = Text("• et Mr.Mottu").apply { styleClass.add("text-fill") }


                vBoxName.children.addAll(ethanCapone, myriamBendimerad, jessicaMinirita, maheraRafiou, martinYans)
                vBoxSubject.children.addAll(sujetCreePar, mrLanoix, mmJaquin, etMrMottu)
                vBoxSubjectCredit.children.addAll(cartesCreees, librairie, vBoxSubject)



                vBoxName.alignment = Pos.CENTER
                vBoxSubjectCredit.alignment = Pos.CENTER
                vBoxSubject.alignment = Pos.CENTER

                vBoxName.prefWidth = 400.0
                vBoxSubjectCredit.prefWidth = 400.0

                vBoxName.spacing = 50.0
                vBoxSubjectCredit.spacing = 50.0
                vBoxSubject.spacing = 10.0


                val separator = Separator().apply {
                        orientation = Orientation.VERTICAL
                }

                hBox.children.addAll(vBoxName, separator, vBoxSubjectCredit)
                BorderPane.setMargin(hBox, Insets(0.0, 0.0,100.0,0.0))

                this.top = PageTitle(" Crédit")
                this.center = hBox
                this.bottom = buttonReturn

        }

        fun applyEventToButton(but: Button, ev : EventHandler<ActionEvent>){
                but.onAction=ev
        }
}