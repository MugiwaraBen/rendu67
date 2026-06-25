
import iut.info1.flip7.cartes.CarteNum
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import kotlin.test.assertEquals
import kotlin.test.assertNotNull


class CarteNumTest {

    @Test
    fun carteNumTest() {
        val carte = CarteNum(6)
        assertNotNull(carte, "Une CarteNum initialisée de manière valide ne doit pas être null")
    }


    @Test
    fun carteNumTest1() {
        assertThrows<IllegalArgumentException>("Une CarteNum ne peut pas être initialiisée à 13 ou plus") {
            CarteNum(13)
        }
    }

    @Test
    fun CarteNumTest2() {
        assertThrows<IllegalArgumentException>("Une CarteNum ne peut pas être initialiisée à -1 ou moins") {
            CarteNum(-2)
        }
    }

    @Test
    fun CarteNumTest3() {

        val carte1 = CarteNum(6)
        val carte2 = CarteNum(6)

        assertEquals(true, carte1.equals(carte2 ),"2 CarteNum de même valeur doivent être égales")
    }


    @Test
    fun CarteNumTest4() {


        val carte1 = CarteNum(3)
        val carte2 = CarteNum(9)

        assertEquals(false, carte1.equals(carte2),"2 CarteNum de valeurs différentes ne doivent pas être égales")
    }


    @Test
    fun CarteNumTest5() {

        val carte1 = CarteNum(3)
        assertEquals(true, carte1.equals(carte1), "Une CarteNum doit être égale à elle-même")
    }


    @Test
    fun CarteNumTest6() {

        val carte = CarteNum(6)
        assertEquals(false, carte.equals(null), "Une CarteNum valide ne doit pas être égale à null")
    }


    @Test
    fun CarteNumTest7() {

        val carte = CarteNum(6)
        assertEquals(false, carte.equals("Jessica"), "Une CarteNum ne doit pas être égale à une chaine de caractères")
    }

    @Test
    fun CarteNumTest8() {
        val carte = CarteNum(7)
        assertEquals("[Carte n°7]", carte.toString())
    }
}