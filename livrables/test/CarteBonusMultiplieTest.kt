import iut.info1.flip7.cartes.CarteBonusPlus
import iut.info1.flip7.cartes.CarteBonusMultiplie
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test
import kotlin.test.assertNotNull
import kotlin.test.assertTrue
import kotlin.test.assertFalse


class CarteBonusMultiplieTest {
    @Test
    fun testConstructeur_CreeObjetAvecSucces() {

        val carte = CarteBonusMultiplie()

        assertNotNull(carte, "L'objet CarteBonusMultiplie ne devrait pas être nul après son instanciation")
    }

    @Test
    fun testEstCarteBonusMultiplie_RetourneTrue() {
        val carte = CarteBonusMultiplie()

        val resultat = carte.estCarteBonusMultiplie()

        assertTrue(resultat, "La méthode estCarteBonusMultiplie() doit retourner true pour cette classe")
    }


    @Test
    fun testEquals_MemeInstance_RetourneTrue() {
        val carte = CarteBonusMultiplie()

        val resultat = carte.equals(carte)

        assertTrue(resultat, "Une carte comparée avec elle-même doit être considérée comme égale ")
    }

    @Test
    fun testEquals_CartesIdentiques_RetourneTrue() {
        val carte1 = CarteBonusMultiplie()
        val carte2 = CarteBonusMultiplie()

        val resultat = carte1.equals(carte2)

        assertTrue(resultat, "Deux instances de CarteBonusMultiplie distinctes doivent être considérées comme égales")
    }

    @Test
    fun testEquals_AvecAutreTypeDeCarte_RetourneFalse() {
        val carteMultiplie = CarteBonusMultiplie()
        val cartePlus = CarteBonusPlus(2)

        val resultat = carteMultiplie.equals(cartePlus)

        assertFalse(resultat, "Une CarteBonusMultiplie ne doit pas être égale à une CarteBonusPlus")
    }

    @Test
    fun testEquals_ObjetAutreType_RetourneFalse() {
        val carte = CarteBonusMultiplie()
        val intrus = "test"

        val resultat = carte.equals(intrus)
        assertFalse(resultat, "Une carte comparée à un type d'objet totalement différent (String) doit retourner false")
    }

    @Test
    fun testToString_FormatStrict() {
        val carte = CarteBonusMultiplie()

        val resultat = carte.toString()

        assertEquals(
            "[Carte Bonus x2]",
            resultat,
            "Le toString de la carte multiplie doit être exactement '[Carte Bonus x2]'"
        )
    }

}