import iut.info1.flip7.cartes.Carte
import iut.info1.flip7.cartes.Carte2ndeChance
import iut.info1.flip7.cartes.Carte3aLaSuite
import iut.info1.flip7.cartes.CarteBonusMultiplie
import iut.info1.flip7.cartes.CarteBonusPlus
import iut.info1.flip7.cartes.CarteNum
import iut.info1.flip7.cartes.CarteStop
import iut.info1.flip7.cartes.OutilsCarte
import iut.info1.flip7.exceptions.MainInvalideException
import iut.info1.flip7.exceptions.PiocheInvalideException
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertDoesNotThrow
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.Arguments
import org.junit.jupiter.params.provider.MethodSource
import java.util.stream.Stream
import kotlin.test.assertEquals
import kotlin.test.assertFails
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class OutilsCarteTest {

    @Test
    fun OutilsCarteTestConstructeur1() {
        assertDoesNotThrow("Le constructeur ne doit pas avoir d'erreur") {
            OutilsCarte()
        }
    }
    @Test
    fun OutilsCarteTestConstructeur2() {
        assertFalse(OutilsCarte() == null, "Le constructeur doit retourner un objet non null")
    }

    @ParameterizedTest
    @MethodSource("cartesInvalides")
    fun testOutilsCartePiocheInvalide(liste : List<Carte>) {
        val outils = OutilsCarte()
        assertThrows<PiocheInvalideException>("$liste n'est pas sensé être une pioche valide") {
            outils.verifiePiocheInitiale(liste)
        }

    }

    @Test
    fun testOutilsCartePiocheValide() {
        val outils = OutilsCarte()
        assertDoesNotThrow("La fonction doit retourner une pioche valide"){outils.verifiePiocheInitiale(CreateListCartes())}
    }



    @ParameterizedTest
    @MethodSource("mainValide")
    fun testOutilsCarteMainValide(liste : List<Carte>){
        val outils = OutilsCarte()
        assertDoesNotThrow("$liste est sensé être une main valide"){
            outils.verifieMainCorrecte(liste)
        }
    }

    @ParameterizedTest
    @MethodSource("mainInvalide")
    fun testOutilsCarteMainInvalide(liste : List<Carte>){
        val outils = OutilsCarte()
        assertThrows<MainInvalideException>("$liste n'est pas sensé être une main valide"){
            outils.verifieMainCorrecte(liste)
        }
    }

    @ParameterizedTest
    @MethodSource("score")
    fun testOutilsCarteScore(liste: List<Carte>, score : Int) {
        val outils = OutilsCarte()
        assertEquals(score, outils.calculScore(liste) ) // On s'assure que les scores sont bien ceux qu'on attends
    }

    @Test
    fun testOutilsCarteScoreDouble(){
        // On verifie que, sans bonus plus, le score avec le bonus multiplier est égale à 2 fois celui sans le bonus
        val liste = listOf<Carte>(
            CarteNum(2),
            CarteNum(3),
            CarteNum(4),
        )
        val liste2 = listOf<Carte>(
            CarteNum(2),
            CarteNum(3),
            CarteNum(4),
            CarteBonusMultiplie()
        )
        val outils = OutilsCarte()
        assertEquals(outils.calculScore(liste2), 2*outils.calculScore(liste))
    }

    @Test
    fun testOutilsCarteScoreDoublePlus(){
        // On verifie que, avec bonus plus, le score avec le bonus multiplier est égale à la somme de 2 fois celui sans le bonus ni les bonus plus, et des bonus plus
        val liste = listOf<Carte>(
            CarteNum(2),
            CarteNum(3),
            CarteNum(4),
            CarteBonusPlus(2)
        )
        val liste2 = listOf<Carte>(
            CarteNum(2),
            CarteNum(3),
            CarteNum(4),
            CarteBonusPlus(2),
            CarteBonusMultiplie()
        )
        val outils = OutilsCarte()
        assertEquals(outils.calculScore(liste2), 2*outils.calculScore(liste) - 2) //le -2 correspond a 2x2-2 (retire le doublage du bonus +2)
    }
    @Test
    fun testOutilsCarteScoreDoubleDoublon(){
        // On verifie que, avec un doublons, le score calculé est 0
        val liste = listOf<Carte>(
            CarteNum(2),
            CarteNum(3),
            CarteNum(4),
            CarteNum(2)
        )
        val outils = OutilsCarte()
        assertEquals(0, outils.calculScore(liste) )
    }

    @ParameterizedTest
    @MethodSource("validFlip7")
    fun testOutilsCarteFlip7Valide(liste: List<Carte>){

        val outils = OutilsCarte()
        assertTrue(outils.estFlip7(liste), "$liste est sensé être une main Flip7")
    }

    @ParameterizedTest
    @MethodSource("invalidFlip7")
    fun testOutilsCarteFlip7Invalide(liste: List<Carte>){
        val outils = OutilsCarte()
        assertFalse(outils.estFlip7(liste), "$liste n'est pas sensé être une main Flip7")
    }


    companion object {
        @JvmStatic
        fun cartesInvalides(): Stream<Arguments> {

            return Stream.of(
                Arguments.of(listOf<Carte>()),
                Arguments.of(listOf<Carte>(CarteNum(1))),
                Arguments.of(CreateListCartes(100)),
                Arguments.of(CreateListCartes(NbBonusCarte = 5)),
                // Arguments.of(CreateListCartes(NbBonusCarte = 7)), // Fait une erreur en s'initialisant, TANT MIEUX
                Arguments.of(CreateListCartes(NbSpecialCarte = 10)),
                Arguments.of(CreateListCartes(NbSpecialCarte = 8)),
                Arguments.of(CreateListCartes(94,0,0)),
            )
        }

        @JvmStatic
        fun mainValide(): Stream<Arguments> {
            return Stream.of(
                Arguments.of( listOf<Carte>(
                    CarteNum(2),
                )),
                Arguments.of( listOf<Carte>(
                    CarteNum(2),
                    CarteNum(2),
                )),
                Arguments.of( listOf<Carte>(
                    Carte3aLaSuite(),
                    Carte3aLaSuite(),
                    Carte3aLaSuite(),
                    CarteStop(),
                    Carte2ndeChance(),
                    Carte2ndeChance(),
                    Carte2ndeChance(),
                )),
                Arguments.of( listOf<Carte>(
                    CarteNum(2),
                    CarteNum(3),
                    CarteNum(4),
                    CarteNum(5),
                    CarteNum(6),
                    CarteStop()
                )),
                Arguments.of( listOf<Carte>(
                    CarteNum(2),
                    Carte3aLaSuite()
                )),
                Arguments.of( listOf<Carte>(
                    CarteNum(2),
                    CarteBonusPlus(2),
                    CarteBonusPlus(4),
                    CarteBonusPlus(6),
                    Carte2ndeChance(),
                    Carte3aLaSuite()
                )),
                Arguments.of( listOf<Carte>(
                    CarteNum(2),
                    CarteNum(1),
                    CarteNum(0),
                    CarteNum(3),
                    CarteNum(4),
                    CarteNum(5),
                    CarteNum(6),
                    CarteBonusMultiplie(),
                    Carte2ndeChance(),
                    CarteBonusPlus(2),
                    CarteBonusPlus(4),
                    CarteBonusPlus(6),
                    CarteBonusPlus(8),
                    CarteBonusPlus(10),
                    CarteStop(),
                    Carte3aLaSuite(),
                )),
            )
        }
        @JvmStatic
        fun mainInvalide(): Stream<Arguments> {
            return Stream.of(
                Arguments.of( listOf<Carte>(
                    CarteNum(2),
                    CarteNum(2),
                    CarteNum(2),
                )),
                Arguments.of( listOf<Carte>(
                    Carte3aLaSuite(),
                    Carte3aLaSuite(),
                    Carte3aLaSuite(),
                    Carte3aLaSuite()
                )),
                Arguments.of( listOf<Carte>(
                    CarteStop(),
                    CarteStop()
                )),
                Arguments.of( listOf<Carte>(

                    Carte2ndeChance(),
                    Carte2ndeChance(),
                    Carte2ndeChance(),
                    Carte2ndeChance(),
                )),
                Arguments.of( listOf<Carte>(
                    CarteBonusMultiplie(),
                    CarteBonusMultiplie(),
                )),

                Arguments.of( listOf<Carte>(
                    CarteNum(2),
                    CarteBonusPlus(2),
                    CarteBonusPlus(2),
                )),

                Arguments.of( listOf<Carte>(
                    CarteNum(2),
                    CarteNum(1),
                    CarteNum(0),
                    CarteNum(3),
                    CarteNum(4),
                    CarteNum(5),
                    CarteNum(6),
                    CarteNum(7), // 1 de trop
                    CarteBonusMultiplie(),
                    Carte2ndeChance(),
                    CarteBonusPlus(2),
                    CarteBonusPlus(4),
                    CarteBonusPlus(6),
                    CarteBonusPlus(8),
                    CarteBonusPlus(10),
                    CarteStop(),
                    Carte3aLaSuite()
                )),
            )
        }

        @JvmStatic
        fun score() : Stream<Arguments> {
            return Stream.of(
                Arguments.of(listOf<Carte>(
                    CarteNum(12),
                    CarteNum(11),
                    CarteNum(10),
                    CarteNum(9),
                ),42),
                Arguments.of(listOf<Carte>(
                    CarteNum(12),
                    CarteNum(11),
                    CarteNum(10),
                    CarteNum(9),
                    CarteBonusMultiplie()

                ),84),
                Arguments.of(listOf<Carte>(
                    CarteNum(12),
                    CarteNum(11),
                    CarteNum(10),
                    CarteNum(9),
                    CarteNum(0),
                    CarteNum(1),
                    CarteNum(2),
                    ),60),
                Arguments.of(listOf<Carte>(
                    CarteNum(12),
                    CarteNum(11),
                    CarteNum(10),
                    CarteNum(9),
                    CarteNum(9),
                ),0),
                Arguments.of(listOf<Carte>(
                    CarteNum(12),
                    CarteNum(11),
                    CarteNum(10),
                    CarteNum(9),
                    CarteNum(0),
                    CarteNum(1),
                    CarteBonusPlus(2),
                ),45),
            )
        }

        @JvmStatic
        fun validFlip7(): Stream<Arguments> {
            return Stream.of(
                Arguments.of( listOf<Carte>(
                    CarteNum(2),
                    CarteNum(4),
                    CarteNum(6),
                    CarteNum(8),
                    CarteNum(10),
                    CarteNum(12),
                    CarteNum(11),
                )),
                Arguments.of( listOf<Carte>(
                    CarteNum(3),
                    CarteBonusPlus(2),
                    CarteNum(4),
                    CarteNum(6),
                    CarteNum(8),
                    CarteNum(10),
                    CarteNum(12),
                    CarteNum(11),
                )),
                Arguments.of( listOf<Carte>(
                    CarteNum(3),
                    CarteBonusPlus(2),
                    Carte2ndeChance(),
                    CarteStop(),
                    Carte3aLaSuite(),
                    CarteNum(4),
                    CarteNum(6),
                    CarteNum(8),
                    CarteNum(10),
                    CarteNum(12),
                    CarteNum(11),
                )),
            )
        }
        @JvmStatic
        fun invalidFlip7(): Stream<Arguments> {
            return Stream.of(
                Arguments.of( listOf<Carte>(
                    CarteNum(2),
                    CarteNum(4),
                    CarteNum(6),
                    CarteNum(8),
                    CarteNum(10),
                    CarteNum(12),

                )),
                Arguments.of( listOf<Carte>(
                    CarteNum(3),
                    CarteBonusPlus(2),
                    CarteNum(3),
                    CarteNum(6),
                    CarteNum(8),
                    CarteNum(10),
                    CarteNum(12),
                    CarteNum(11),
                )),
                Arguments.of( listOf<Carte>(
                    CarteNum(3),
                    CarteBonusPlus(4),
                    CarteNum(6),
                    CarteNum(8),
                    CarteNum(10),
                    CarteNum(12),
                    CarteNum(11),
                )),
            )
        }
    }


}