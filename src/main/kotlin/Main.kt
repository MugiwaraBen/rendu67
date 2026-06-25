import controler.ControllerGameSetting
import controler.ControllerGameSettingAdd
import controler.ControllerGameSettingDelete
import controler.ControllerGameSettingPlusMinus
import controler.ControllerNavigation
import controler.GameBotPlayController
import controler.GamePickController
import controler.GameStopController
import iut.info1.flip7.Flip7
import iut.info1.flip7.IJoueur
import iut.info1.flip7.cartes.Carte
import iut.info1.flip7.cartes.Carte2ndeChance
import iut.info1.flip7.cartes.Carte3aLaSuite
import iut.info1.flip7.cartes.CarteBonusMultiplie
import iut.info1.flip7.cartes.CarteBonusPlus
import iut.info1.flip7.cartes.CarteNum
import iut.info1.flip7.cartes.CarteStop
import iut.info1.flip7.exceptions.PiocheInvalideException
import javafx.application.Application
import javafx.scene.Scene
import javafx.stage.Stage
import utility.Joueur
import model.ModelGameSetting
import utility.JoueurBot
import vue.VueJeu
import vue.VuePrincipale
import vue.VueCredit
import vue.VueGameSetting
import vue.VueRegle


const val width = 1920.0 // a ne pas modifier
const val height = 1080.0 // a ne pas modifier

fun CreateListCartes(
    NbNumCarte: Int = 79,
    NbSpecialCarte: Int = 9,
    NbBonusCarte: Int = 6
): List<Carte> {

    if (NbNumCarte !in -1000..1000) throw PiocheInvalideException("")
    if (NbSpecialCarte !in 0..1000) throw PiocheInvalideException("")
    if (NbBonusCarte !in 0..1000) throw PiocheInvalideException("")

    val cartes = mutableListOf<Carte>()

    // -----------------------
    // CARTES NUMÉROTÉES
    // -----------------------
    var valeur = 0
    var remaining = NbNumCarte

    while (remaining > 0) {
        val repeat = if (valeur == 0) 1 else valeur
        repeat(repeat) {
            if (remaining <= 0) return@repeat
            cartes.add(CarteNum(valeur))
            remaining--
        }

        valeur = if (valeur >= 12) 1 else valeur + 1
    }

    // -----------------------
    // BONUS MULTIPLIÉ (toujours 1)
    // -----------------------
    cartes.add(CarteBonusMultiplie())

    // -----------------------
    // BONUS PLUS
    // -----------------------
    var bonusValue = 2
    repeat(NbBonusCarte - 1) { // car 1 déjà utilisé implicitement
        cartes.add(CarteBonusPlus(bonusValue))
        bonusValue += 2
    }

    // -----------------------
    // CARTES SPÉCIALES
    // distribution EXACTE
    // -----------------------
    val specials = listOf(
        { CarteStop() },
        { Carte2ndeChance() },
        { Carte3aLaSuite() }
    )

    for (i in 0 until NbSpecialCarte) {
        cartes.add(specials[i % specials.size]())
    }

    return cartes.toList()
}


class MainFlip7 : Application() {


    lateinit var primaryStage: Stage
        private set


    //model
    val modelGameSetting = ModelGameSetting()


    //Controlleur de navigation
    val controllerNavigation = ControllerNavigation(this)


    // Vue
    val vueCredit = VueCredit()
    val vuePrincipale = VuePrincipale()
    val vueGameSetting = VueGameSetting()
    val vueRegle = VueRegle()

    // Pour initialiser la vue jeu, qui sera remplacé après
    val listInitial = listOf<IJoueur>(Joueur("a"), JoueurBot("b"), JoueurBot("c"), JoueurBot("d"))

    var vueJeu = VueJeu(listInitial)
    var flip7 = Flip7(4, listInitial,CreateListCartes())

    // Controlleur
    val controllerGameSetting = ControllerGameSetting(this)
    val controllerGameSettingAdd = ControllerGameSettingAdd(this)
    val controllerGameSettingDelete = ControllerGameSettingDelete(this)
    val controllerGameSettingPlusMinus = ControllerGameSettingPlusMinus(this)

    //****
    var controllerGameStop = GameStopController(vueJeu, flip7, this)
    var controllerGameBot = GameBotPlayController(vueJeu, flip7, this)
    var controllerGamePick = GamePickController(vueJeu, flip7, this)
    // En soit ceux la ne sont pas necessaire car ce n'est meme pas dans cette classe ou ils sont appliqués


    override fun start(stage: Stage) {

        this.primaryStage = stage
        primaryStage.isResizable = false

        vuePrincipale.applyEventToButton(vuePrincipale.buttonStart, controllerNavigation)
        vuePrincipale.applyEventToButton(vuePrincipale.buttonRule, controllerNavigation)
        vuePrincipale.applyEventToButton(vuePrincipale.buttonCredit, controllerNavigation)

        vueCredit.applyEventToButton(vueCredit.buttonReturn, controllerNavigation)

        vueGameSetting.addControllerHUD(controllerGameSettingAdd, controllerGameSettingDelete)
        vueGameSetting.applyEventToButton(vueGameSetting.buttonReturn, controllerNavigation)
        vueGameSetting.applyEventToButton(vueGameSetting.buttonStartGame, controllerNavigation)
        vueGameSetting.applyEventToButton(vueGameSetting.buttonPlus, controllerGameSettingPlusMinus)
        vueGameSetting.applyEventToButton(vueGameSetting.buttonMinus, controllerGameSettingPlusMinus)
        vueGameSetting.applyEventToButton(vueGameSetting.buttonAddPlayer, controllerGameSettingAdd)
        vueGameSetting.applyEventToButton(vueGameSetting.buttonAddBot, controllerGameSettingAdd)

        vueRegle.applyEventToButton(vueRegle.buttonReturn, controllerNavigation)

        val scene = Scene(vuePrincipale, width, height)

        scene.stylesheets.add(javaClass.getResource("/style/styleMain.css")?.toExternalForm())
        primaryStage.title="Flip7"
        primaryStage.scene=scene
        primaryStage.show()

        controllerGameSetting.updatePlayerList()
        controllerGameSetting.updateVueEndScore()

    }
}


fun main() {
    Application.launch(MainFlip7::class.java)

}