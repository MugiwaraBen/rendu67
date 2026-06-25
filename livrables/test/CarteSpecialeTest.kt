import iut.info1.flip7.cartes.Carte2ndeChance
import iut.info1.flip7.cartes.Carte3aLaSuite
import iut.info1.flip7.cartes.CarteStop
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class carteTest{

    //Tests Carte2ndChance
    @Test
    fun testEstCarte2ndchance1(){
        val carte = Carte2ndeChance()
        assertEquals(true, carte.estCarte2ndeChance(), "Une Carte2ndeChance doit l'être")
    }
    @Test
    fun testEstCarte2ndchance2(){
        val carte2 = Carte2ndeChance()
        assertEquals(false,carte2.estCarte3aLaSuite(), "Une Carte2ndeChance ne doit pas être une Carte3aLaSuite")
    }
    @Test
    fun testEstCarte2ndchance3(){
        var carte3 = Carte2ndeChance()
        assertEquals(false,carte3.estCarteStop(), "Une Carte2ndeChance ne doit pas être une CarteStop")
    }
    @Test
    fun testEstCarte2ndChanceEquals (){
        val carte4 = Carte2ndeChance()
        assertEquals(true, carte4.equals(carte4), "Une Carte2ndeChance doit être égale à elle-même")
    }
    @Test
    fun testEstCarte2ndChanceEquals1(){
        val carte5 = Carte2ndeChance()
        val carte6 = CarteStop()
        assertEquals(false,carte5.equals(carte6), "Une Carte2ndeChance ne doit pas être égale à une CarteStop")
    }
    @Test
    fun testEstCarte2ndChanceEquals2(){
        val carte5 = Carte2ndeChance()
        val carte6 = Carte2ndeChance()
        assertEquals(true,carte5.equals(carte6), "Une Carte2ndeChance doit etre égale à une autre Carte2ndeChance")
    }
    @Test
    fun testEstCarte2ndChanceEquals3(){
        val carte7 = Carte2ndeChance()
        assertEquals(false,carte7.equals(other = null), "Une Carte2ndeChance ne doit pas être égale à null")
    }
    @Test
    fun testEstCarte2ndChanceEquals4(){
        val carte7 = Carte2ndeChance()
        assertEquals(false,carte7.equals(other = "bonjour"), "Une Carte2ndeChance ne doit pas être égale à une chaine de caractères")
    }
     @Test
     fun testEstCarte2ndChanceString(){
         val carte8 = Carte2ndeChance()
         print(carte8.valeur)
         assertEquals("[Carte 2nde chance]",carte8.toString())
     }

    //Tests Carte3alasuite
    @Test
    fun testEstCarte3aLaSuite1(){
        val card= Carte3aLaSuite()
        assertEquals(true, card.estCarte3aLaSuite(), "Une Carte3aLaSuite doit l'être")
    }
    @Test
    fun testEstCarte3aLaSuite2(){
        val card2 = Carte3aLaSuite()
        assertEquals(false,card2.estCarte2ndeChance(), "Une Carte3aLaSuite ne doit pas être une Carte2ndeChance")
    }
    @Test
    fun testEstCarte3aLaSuite3(){
        var card3 = Carte3aLaSuite()
        assertEquals(false,card3.estCarteStop(), "Une Carte3aLaSuite ne doit pas être une CarteStop")
    }


    @Test
    fun testEstCarte3aLaSuiteEquals (){
        val card4 = Carte3aLaSuite()
        assertEquals(true, card4.equals(card4),"Une Carte3aLaSuite doit être égale à elle-même")
    }
    @Test
    fun testEstCarte3aLaSuiteEquals1 (){
        val card5 = Carte3aLaSuite()
        val card6 = Carte3aLaSuite()
        assertEquals(true,card5.equals(card6),"Une Carte3aLaSuite doit etre égale à une autre Carte3aLaSuite")
    }
    @Test
    fun testEstCarte3aLaSuiteEquals3 (){
        val card5 = Carte3aLaSuite()
        val card6 = CarteStop()
        assertEquals(false,card5.equals(card6),"Une Carte3aLaSuite ne doit pas être égale à une CarteStop")
    }
    @Test
    fun  testEstCarte3aLaSuiteEquals2(){
        val card7 = Carte3aLaSuite()
        assertEquals(false,card7.equals(other = null),"Une Carte3aLaSuite ne doit pas être égale à null")
    }
    @Test
    fun testEstCarte3alaSuite4(){
        val carte7 = Carte3aLaSuite()
        assertEquals(false,carte7.equals(other = "bonsoir"),"Une Carte3aLaSuite ne doit pas être égale à une chaine de caractères")
    }
    @Test
    fun testEstCarte3alaSuiteString(){
        val card8 = Carte3aLaSuite()
        print(card8.valeur)
        assertEquals("[Carte 3 à la suite]",card8.toString())
    }



    //Tests CarteStop
    @Test
    fun testEstCarteStop1(){
        val cart = CarteStop()
        assertEquals(true, cart.estCarteStop(),"Une CarteStop doit l'être")
    }
    @Test
    fun testEstCarteStop2(){
        val cart2 = CarteStop()
        assertEquals(false,cart2.estCarte2ndeChance(),"Une CarteStop ne doit pas être une Carte2ndeChance")
    }
    @Test
    fun testEstCarteStop3(){
        var cart3 = Carte3aLaSuite()
        assertEquals(true,cart3.estCarte3aLaSuite(),"Une CarteStop ne doit pas être une Carte3aLaSuite")
    }
    @Test
    fun testEstCarteStopEquals (){
        val cart4 = CarteStop()
        assertEquals(true, cart4.equals(cart4),"Une CarteStop doit être égale à elle-même")
    }
    @Test
    fun testEstCarteStopEquals1 (){
        val cart5 = CarteStop()
        val cart6 = CarteStop()
        assertEquals(true,cart5.equals(cart6),"Une CarteStop doit etre égale à une autre CarteStop")
    }
    @Test
    fun testEstCarteStopEquals3 (){
        val cart5 = CarteStop()
        val cart6 = Carte2ndeChance()
        assertEquals(false,cart5.equals(cart6),"Une CarteStop ne doit pas être égale à une Carte2ndeChance")
    }
    @Test
    fun  testEstCarteStopEquals2(){
        val cart7 = CarteStop()
        assertEquals(false,cart7.equals(other = null),"Une CarteStop ne doit pas être égale à null")
    }
    @Test
    fun testEstCarteStopEquals4(){
        val carte7 = CarteStop()
        assertEquals(false,carte7.equals(other = "bonne"),"Une CarteStop ne doit pas être égale à une chaine de caractères")
    }
    @Test
    fun testEstCarteStopString(){
        val cart8 = CarteStop()
        print(cart8.valeur)
        assertEquals("[Carte Stop]",cart8.toString())
    }
}
