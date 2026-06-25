import iut.info1.flip7.cartes.CarteBonusPlus
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.api.Test
import kotlin.test.assertTrue
import kotlin.test.assertFalse
import kotlin.test.assertNotNull

class CarteBonusPlusTest {


    @Test
    fun testConstructeur_ValeurZero_LeveException() {
        val valeurInvalide = 0
        assertThrows<IllegalArgumentException>("Une valeur de 0 devrait lever un IllegalArgumentException") {
            CarteBonusPlus(valeurInvalide)
        }
    }

    @Test
    fun testConstructeur_ValeurNegativeExtreme_LeveException() {
        val valeurInvalide = Int.MIN_VALUE
        assertThrows<IllegalArgumentException>("Une valeur Int.MIN_VALUE devrait lever un IllegalArgumentException") {
            CarteBonusPlus(valeurInvalide)
        }
    }

    @Test
    fun testConstructeur_ValeurTropGrande11_LeveException() {
        val valeurInvalide = 11
        assertThrows<IllegalArgumentException>("Une valeur de 11 devrait lever un IllegalArgumentException") {
            CarteBonusPlus(valeurInvalide)
        }
    }

    @Test
    fun testConstructeur_ValeurTropGrande42_LeveException() {
        val valeurInvalide = 42
        assertThrows<IllegalArgumentException>("Une valeur de 42 devrait lever un IllegalArgumentException") {
            CarteBonusPlus(valeurInvalide)
        }
    }

    @Test
    fun testConstructeur_ValeurTropGrande_LeveException() {
        val valeurInvalide = Int.MAX_VALUE
        assertThrows<IllegalArgumentException>("Une valeur Int.MAX_VALUE devrait lever un IllegalArgumentException") {
            CarteBonusPlus(valeurInvalide)
        }
    }

    @Test
    fun testConstructeur_ValeurImpaire3_LeveException() {
        val valeurInvalide = 3
        assertThrows<IllegalArgumentException>("Une valeur de 3 devrait lever un IllegalArgumentException") {
            CarteBonusPlus(valeurInvalide)
        }
    }

    @Test
    fun testConstructeur_ValeurImpaire5_LeveException() {
        val valeurInvalide = 5
        assertThrows<IllegalArgumentException>("Une valeur de 5 devrait lever un IllegalArgumentException") {
            CarteBonusPlus(valeurInvalide)
        }
    }

    @Test
    fun testConstructeur_ValeurImpaire7_LeveException() {
        val valeurInvalide = 7
        assertThrows<IllegalArgumentException>("Une valeur de 7 devrait lever un IllegalArgumentException") {
            CarteBonusPlus(valeurInvalide)
        }
    }

    @Test
    fun testConstructeur_ValeurImpaire9_LeveException() {
        val valeurInvalide = 9
        assertThrows<IllegalArgumentException>("Une valeur de 9 devrait lever un IllegalArgumentException") {
            CarteBonusPlus(valeurInvalide)
        }
    }



    @Test
    fun testConstructeur_ValeurPaireValide2_CreeObjet() {
        val carte = CarteBonusPlus(2)

        assertNotNull(carte, "L'objet carte ne devrait pas être nul après une instanciation valide")
    }
    @Test
    fun testConstructeur_ValeurPaireValide4_CreeObjet() {
        val carte = CarteBonusPlus(4)

        assertNotNull(carte, "L'objet carte ne devrait pas être nul après une instanciation valide")
    }
    @Test
    fun testConstructeur_ValeurPaireValide6_CreeObjet() {
        val carte = CarteBonusPlus(6)

        assertNotNull(carte, "L'objet carte ne devrait pas être nul après une instanciation valide")
    }
    @Test
    fun testConstructeur_ValeurPaireValide8_CreeObjet() {
        val carte = CarteBonusPlus(8)

        assertNotNull(carte, "L'objet carte ne devrait pas être nul après une instanciation valide")
    }
    @Test
    fun testConstructeur_ValeurPaireValide10_CreeObjet() {
        val carte = CarteBonusPlus(10)

        assertNotNull(carte, "L'objet carte ne devrait pas être nul après une instanciation valide")
    }

    @Test
    fun testEstCarteBonusPlus2() {
        val carte = CarteBonusPlus(2)

        val resultat = carte.estCarteBonusPlus()

        assertTrue(resultat, "La méthode estCarteBonusPlus() devrait retourner true pour cette classe")
    }

    @Test
    fun testEstCarteBonusPlus4() {
        val carte = CarteBonusPlus(4)

        val resultat = carte.estCarteBonusPlus()

        assertTrue(resultat, "La méthode estCarteBonusPlus() devrait retourner true pour cette classe")
    }

    @Test
    fun testEstCarteBonusPlus6() {
        val carte = CarteBonusPlus(6)

        val resultat = carte.estCarteBonusPlus()

        assertTrue(resultat, "La méthode estCarteBonusPlus() devrait retourner true pour cette classe")
    }
    @Test
    fun testEstCarteBonusPlus8() {
        val carte = CarteBonusPlus(8)

        val resultat = carte.estCarteBonusPlus()

        assertTrue(resultat, "La méthode estCarteBonusPlus() devrait retourner true pour cette classe")
    }
    @Test
    fun testEstCarteBonusPlus10() {
        val carte = CarteBonusPlus(10)

        val resultat = carte.estCarteBonusPlus()

        assertTrue(resultat, "La méthode estCarteBonusPlus() devrait retourner true pour cette classe")
    }

    @Test
    fun testEquals_CartesIdentiques_RetourneTrue() {
        val carte1 = CarteBonusPlus(4)
        val carte2 = CarteBonusPlus(4)

        val resultat = carte1.equals(carte2)

        assertTrue(resultat, "Deux cartes distinctes ayant la même valeur devraient être considérées comme égales")
    }

    @Test
    fun testEquals_CartesDifferentes_RetourneFalse() {
        val carte1 = CarteBonusPlus(4)
        val carte2 = CarteBonusPlus(8)

        val resultat = carte1.equals(carte2)

        assertFalse(resultat, "Deux cartes ayant des valeurs différentes ne devraient pas être égales")
    }

    @Test
    fun testEquals_MemeInstance_RetourneTrue() {
        val carte = CarteBonusPlus(4)

        val resultat = carte.equals(carte)

        assertTrue(resultat, "Une carte comparée avec elle-même doit être considérée comme égale")
    }

    @Test
    fun testEquals_ObjetAutreType_RetourneFalse() {
        val carte = CarteBonusPlus(4)
        val intrus = "test"

        val resultat = carte.equals(intrus)

        assertFalse(resultat, "Une carte comparée à un type d'objet totalement différent doit retourner false")
    }

    @Test
    fun testToString_ContientValeur() {
        val carte = CarteBonusPlus(8)

        val resultat = carte.toString()

        assertTrue(
            resultat.contains("[Carte Bonus"),
            "La chaîne retournée ('$resultat') devrait respecter le format de l'application et contenir '[Carte Bonus'"
        )


    }

}