
import iut.info1.flip7.Flip7
import iut.info1.flip7.IJoueur
import iut.info1.flip7.cartes.Carte
import iut.info1.flip7.cartes.Carte2ndeChance
import iut.info1.flip7.cartes.Carte3aLaSuite
import iut.info1.flip7.cartes.CarteBonusMultiplie
import iut.info1.flip7.cartes.CarteBonusPlus
import iut.info1.flip7.cartes.CarteNum
import iut.info1.flip7.cartes.CarteStop
import iut.info1.flip7.etats.EtatJoueur
import iut.info1.flip7.etats.EtatPartie
import iut.info1.flip7.exceptions.CarteInvalideException
import iut.info1.flip7.exceptions.EtatPartieInvalideException
import iut.info1.flip7.exceptions.PiocheInvalideException
import iut.info1.flip7.exceptions.ListeJoueursInvalideException
import iut.info1.flip7.exceptions.NombreJoueursInvalideException
import iut.info1.flip7.exceptions.ScoreFinPartieInvalideException
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.Arguments
import org.junit.jupiter.params.provider.MethodSource
import java.util.stream.Stream
import kotlin.test.assertEquals
import kotlin.test.assertTrue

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


class Flip7Test {


    @ParameterizedTest
    @MethodSource("JoueursInvalid")
    fun JoueurInvalidTest(nombre : Int) {
        assertThrows<NombreJoueursInvalideException> { Flip7(nombre, listOf(), listOf()) }
    }

    @ParameterizedTest
    @MethodSource("JoueurDivNbJoueur")
    fun JoueurDivNbJoueurTest(nombre : Int, list: List<IJoueur>){
        assertThrows<ListeJoueursInvalideException> { Flip7(nombre, list, listOf()) }
    }


    @ParameterizedTest
    @MethodSource("ListInvalid")
    fun piocheInvalidTest(list: List<Carte>){
        assertThrows<PiocheInvalideException>{ Flip7(2, listOf(Joueur(""), Joueur("")), list) }
    }

    @ParameterizedTest
    @MethodSource("ScoreInvalid")
    fun ScoreFinPartieInvalidTest(nombre : Int){
        assertThrows<ScoreFinPartieInvalideException> { Flip7(2, listOf(Joueur("1"), Joueur("2")), cartes = listOf(), debug = true, scoreFinPartie = nombre) }
    }


    @Test
    fun JoueurCourantPiocheUneCarteTest1(){
        val partie = Flip7(2, joueurs = listOf(Joueur("1"), Joueur("2")), listOf(CarteNum(1)), debug = true)

        assertEquals(EtatPartie.ATTENTE_CHOIX_JOUEUR, partie.etatPartie)
        assertEquals(EtatJoueur.JOUE_ENCORE, partie.etatJoueur[0] )
        partie.joueurCourantPiocheUneCarte()
        assertEquals(EtatPartie.ATTENTE_CHOIX_JOUEUR, partie.etatPartie)
        assertEquals(EtatJoueur.JOUE_ENCORE, partie.etatJoueur[0] )
    }

    @Test
    fun JoueurCourantDitStop1Test(){
        val partie = Flip7(2, joueurs = listOf(Joueur("1"), Joueur("2")), listOf(CarteNum(1)), debug = true)

        assertEquals(EtatPartie.ATTENTE_CHOIX_JOUEUR, partie.etatPartie)
        assertEquals(EtatJoueur.JOUE_ENCORE, partie.etatJoueur[0] )
        partie.joueurCourantDitStop()
        assertEquals(EtatPartie.ATTENTE_CHOIX_JOUEUR, partie.etatPartie)
        assertEquals(EtatJoueur.STOP, partie.etatJoueur[0] )
    }
    @Test
    fun JoueurCourantCibleStop1Test1(){
        val partie = Flip7(2, joueurs = listOf(Joueur("1"), Joueur("2")), listOf(CarteStop()), debug = true)

        assertEquals(EtatPartie.ATTENTE_CHOIX_JOUEUR, partie.etatPartie)
        assertEquals(EtatJoueur.JOUE_ENCORE, partie.etatJoueur[0] )
        val carte = partie.joueurCourantPiocheUneCarte()
        assertEquals(EtatPartie.ATTENTE_CIBLE_STOP, partie.etatPartie)
        partie.joueurCourantCibleStop(carte, 1)
        assertEquals(EtatPartie.ATTENTE_CHOIX_JOUEUR, partie.etatPartie)
        assertEquals(EtatJoueur.JOUE_ENCORE, partie.etatJoueur[0] )
    }
    @Test
    fun JoueurCourantCibleStop1Test2(){
        val partie = Flip7(2, joueurs = listOf(Joueur("1"), Joueur("2")), listOf(Carte2ndeChance()), debug = true)

        assertEquals(EtatPartie.ATTENTE_CHOIX_JOUEUR, partie.etatPartie)
        assertEquals(EtatJoueur.JOUE_ENCORE, partie.etatJoueur[0] )
        val carte = partie.joueurCourantPiocheUneCarte()
        assertThrows<EtatPartieInvalideException> { partie.joueurCourantCibleStop(carte, 2) }
    }
    @Test
    fun JoueurCourantCibleStop1Test3(){
        val partie = Flip7(2, joueurs = listOf(Joueur("1"), Joueur("2")), listOf(CarteStop()), debug = true)

        assertEquals(EtatPartie.ATTENTE_CHOIX_JOUEUR, partie.etatPartie)
        assertEquals(EtatJoueur.JOUE_ENCORE, partie.etatJoueur[0] )
        partie.joueurCourantPiocheUneCarte()
        assertThrows< CarteInvalideException> { partie.joueurCourantCibleStop(Carte3aLaSuite(), 2) }
    }

    @Test
    fun JoueurCourantCible3aLaSuiteTest1(){
        val partie = Flip7(2, joueurs = listOf(Joueur("1"), Joueur("2")), listOf(Carte3aLaSuite(), CarteNum(1),CarteNum(1),CarteNum(1)), debug = true)

        assertEquals(EtatPartie.ATTENTE_CHOIX_JOUEUR, partie.etatPartie)
        assertEquals(EtatJoueur.JOUE_ENCORE, partie.etatJoueur[0] )
        val carte = partie.joueurCourantPiocheUneCarte()
        assertEquals(EtatPartie.ATTENTE_CIBLE_3SUITE, partie.etatPartie)
        partie.joueurCourantCible3aLaSuite(carte, 1)
        assertEquals(EtatPartie.ATTENTE_CHOIX_JOUEUR, partie.etatPartie)
        assertEquals(EtatJoueur.JOUE_ENCORE, partie.etatJoueur[0] )
    }
    @Test
    fun JoueurCourantCible3aLaSuiteTest2(){
        val partie = Flip7(2, joueurs = listOf(Joueur("1"), Joueur("2")), listOf(CarteStop(), CarteNum(1),CarteNum(1),CarteNum(1)), debug = true)

        assertEquals(EtatPartie.ATTENTE_CHOIX_JOUEUR, partie.etatPartie)
        assertEquals(EtatJoueur.JOUE_ENCORE, partie.etatJoueur[0] )
        val carte = partie.joueurCourantPiocheUneCarte()
        assertThrows<EtatPartieInvalideException> { partie.joueurCourantCible3aLaSuite(carte, 1) }
    }
    @Test
    fun JoueurCourantCibl3aLaSuiteTest3(){
        val partie = Flip7(2, joueurs = listOf(Joueur("1"), Joueur("2")), listOf(Carte3aLaSuite(), CarteNum(1),CarteNum(1),CarteNum(1)), debug = true)

        assertEquals(EtatPartie.ATTENTE_CHOIX_JOUEUR, partie.etatPartie)
        assertEquals(EtatJoueur.JOUE_ENCORE, partie.etatJoueur[0] )
        partie.joueurCourantPiocheUneCarte()
        assertThrows< CarteInvalideException> { partie.joueurCourantCible3aLaSuite(CarteStop(), 1) }
    }


    @Test
    fun NouvelleMancheTEST1(){
        val partie = Flip7(2, joueurs = listOf(Joueur("1"), Joueur("2")), listOf(Carte3aLaSuite(), CarteNum(1),CarteNum(1),CarteNum(1)), debug = true)

        assertEquals(EtatPartie.ATTENTE_CHOIX_JOUEUR, partie.etatPartie)
        assertEquals(EtatJoueur.JOUE_ENCORE, partie.etatJoueur[0] )

        partie.joueurCourantDitStop()

        assertEquals(EtatPartie.ATTENTE_CHOIX_JOUEUR, partie.etatPartie)
        assertEquals(EtatJoueur.STOP, partie.etatJoueur[0] )
        assertEquals(EtatJoueur.JOUE_ENCORE, partie.etatJoueur[1] )

        partie.joueurCourantDitStop()

        assertEquals(EtatPartie.MANCHE_TERMINEE, partie.etatPartie)
        assertEquals(EtatJoueur.STOP, partie.etatJoueur[0] )
        assertEquals(EtatJoueur.STOP, partie.etatJoueur[1] )


        //l'état nouvelle manche n'est pas initier

        /*
        partie.nouvelleManche()

        assertEquals(EtatPartie.ATTENTE_CHOIX_JOUEUR, partie.etatPartie)
        assertEquals(EtatJoueur.JOUE_ENCORE, partie.etatJoueur[0] )
        assertEquals(EtatJoueur.JOUE_ENCORE, partie.etatJoueur[1] )
        */
    }










    companion object {

        @JvmStatic
        fun JoueursInvalid(): Stream<Arguments?>? {

            return Stream.of(
                Arguments.of(Int.MIN_VALUE),
                Arguments.of(-56),
                Arguments.of(1),
                Arguments.of(5),
                Arguments.of(99),
                Arguments.of(Int.MAX_VALUE)
            )
        }

        @JvmStatic
        fun JoueurDivNbJoueur() : Stream<Arguments?>? {
            return Stream.of(
                Arguments.of(2, listOf(Joueur(""), Joueur(""),Joueur(""))),
                Arguments.of(2, listOf(Joueur(""),Joueur(""),Joueur(""),Joueur(""))),
                Arguments.of(3, listOf(Joueur(""),Joueur(""))),
                Arguments.of(3,listOf(Joueur(""),Joueur(""),Joueur(""),Joueur(""),)),
                Arguments.of(4, listOf(Joueur(""),Joueur(""))),
                Arguments.of(4, listOf(Joueur(""),Joueur(""),Joueur("")))
            )
        }



        @JvmStatic
        fun ListInvalid() : Stream<Arguments?>? {
            return Stream.of(
<<<<<<< HEAD
                Arguments.of(listOf<Carte>())
=======
<<<<<<< HEAD
                Arguments.of(List(0) { CarteNum(1) }),
                Arguments.of(List(10) { CarteNum(1) }),
                Arguments.of(List(93) { CarteNum(1) }),
                Arguments.of(List(95) { CarteNum(1) }),
                Arguments.of(List(200) { CarteNum(1) }),
=======
                Arguments.of(listOf<Carte>())
>>>>>>> c7c00c5 (modif truc incomprehensiblement placé et ecrit dans des tests)
>>>>>>> flip7
            )
        }
        @JvmStatic
        fun ScoreInvalid() : Stream<Arguments?>? {
            return Stream.of(
                Arguments.of(Int.MIN_VALUE),
                Arguments.of(Int.MAX_VALUE + 1),
                Arguments.of(-420),
                Arguments.of(-1),
                Arguments.of(0),
                Arguments.of(-111),
                Arguments.of(-37),
                Arguments.of(-792310),
            )
        }


    }
}