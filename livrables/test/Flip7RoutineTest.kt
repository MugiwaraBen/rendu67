import iut.info1.flip7.Flip7
import iut.info1.flip7.cartes.*
import iut.info1.flip7.etats.EtatJoueur
import iut.info1.flip7.etats.EtatPartie
import iut.info1.flip7.exceptions.CarteInvalideException
import iut.info1.flip7.exceptions.JoueurNonActifException
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows

class Flip7RoutineTest {

    @Test
    fun Flip7RoutineTest() {
        /**
         * Scénario : Partie complète avec 4 joueurs
         *
         * Contexte : 4 joueurs : J1, J2, J3, J4. Mode debug activé.
         *
         * Mise en place de la pioche (dans l'ordre) :
         * - CarteNum(4), CarteNum(6), CarteBonusPlus(2), CarteNum(2),
         *   CarteNum(4), Carte3aLaSuite, CarteNum(5), CarteNum(3),
         *   CarteNum(12), CarteStop
         *
         * Déroulement :
         * 1.  J1 pioche un 4       -> main : [4],         état : JOUE_ENCORE, joueur suivant : J2
         * 2.  J2 pioche un 6       -> main : [6],         état : JOUE_ENCORE, joueur suivant : J3
         * 3.  J3 pioche BonusPlus  -> main : [BonusPlus], état : JOUE_ENCORE, joueur suivant : J4
         * 4.  J4 pioche un 2       -> main : [2],         état : JOUE_ENCORE, joueur suivant : J1
         * 5.  J1 pioche un 4       -> DOUBLON ! J1 passe en PERDU, joueur suivant : J2
         * 6.  J2 pioche Carte3aLaSuite -> partie en ATTENTE_CIBLE_3SUITE
         *     - J2 essaie de cibler J1 (PERDU) -> JoueurNonActifException levée
         *     - J2 cible J3 -> J3 pioche 3 cartes de suite
         *     - Partie repasse en ATTENTE_CHOIX_JOUEUR, joueur courant : J3
         * 7.  J3 pioche un 11      -> main : [11],        état : JOUE_ENCORE, joueur suivant : J4
         * 8.  J4 pioche CarteStop  -> partie en ATTENTE_CIBLE_STOP
         *     - J4 essaie de cibler J1 (PERDU) -> JoueurNonActifException levée
         *     - J4 cible J3 -> J3 passe en STOP
         *     - Partie repasse en ATTENTE_CHOIX_JOUEUR, joueur courant : J4
         * 9.  J2 dit Stop -> J2 passe en STOP
         * 10.  J4 dit Stop -> J4 passe en STOP
         *     -> Plus aucun joueur actif, partie en MANCHE_TERMINEE
         *
         * Vérifications :
         * - J1 est PERDU après son doublon
         * - J2 est STOP après avoir dit stop
         * - J3 est STOP après avoir été ciblé par CarteStop
         * - J4 est STOP après avoir dit stop
         * - La manche se termine correctement
         */

        val piochePourTest = listOf(
            CarteNum(4),
            CarteNum(6),
            CarteBonusPlus(2),
            CarteNum(2),
            CarteNum(4),
            Carte3aLaSuite(),
            CarteNum(5),
            CarteNum(3),
            CarteNum(12),
            CarteNum(11),
            CarteStop()
        )

        val listeJoueurs = listOf(Joueur("J1"), Joueur("J2"), Joueur("J3"), Joueur("J4"))

        val partie = Flip7(
            nbJoueurs = 4,
            joueurs = listeJoueurs,
            cartes = piochePourTest,
            debug = true
        )

        assertEquals(0, partie.joueurCourant)
        assertEquals(EtatPartie.ATTENTE_CHOIX_JOUEUR, partie.etatPartie)

        val c1 = partie.joueurCourantPiocheUneCarte()
        assertTrue(c1 is CarteNum && c1.valeur == 4)
        assertEquals(1, partie.joueurCourant)

        val c2 = partie.joueurCourantPiocheUneCarte()
        assertTrue(c2 is CarteNum && c2.valeur == 6)
        assertEquals(2, partie.joueurCourant)

        val c3 = partie.joueurCourantPiocheUneCarte()
        assertTrue(c3 is CarteBonusPlus)
        assertEquals(3, partie.joueurCourant)

        val c4 = partie.joueurCourantPiocheUneCarte()
        assertTrue(c4 is CarteNum && c4.valeur == 2)
        assertEquals(0, partie.joueurCourant)

        val c1Doublon = partie.joueurCourantPiocheUneCarte()
        assertEquals(EtatJoueur.PERDU, partie.etatJoueur[0])
        assertEquals(1, partie.joueurCourant)

        val c2Speciale = partie.joueurCourantPiocheUneCarte()

        assertTrue(c2Speciale is Carte3aLaSuite)
        assertEquals(EtatPartie.ATTENTE_CIBLE_3SUITE, partie.etatPartie)

        assertThrows<JoueurNonActifException> {
            partie.joueurCourantCible3aLaSuite(c2Speciale, 0)
        }

        val cartesPiocheesCible = partie.joueurCourantCible3aLaSuite(c2Speciale, 2)
        assertEquals(3, cartesPiocheesCible.size)
        assertEquals(EtatPartie.ATTENTE_CHOIX_JOUEUR, partie.etatPartie)
        assertEquals(2, partie.joueurCourant)

        val c5 = partie.joueurCourantPiocheUneCarte()
        assertTrue(c5 is CarteNum && c5.valeur == 11)
        assertEquals(3, partie.joueurCourant)

        val c4Stop = partie.joueurCourantPiocheUneCarte()
        assertTrue(c4Stop is CarteStop)
        assertEquals(EtatPartie.ATTENTE_CIBLE_STOP, partie.etatPartie)

        assertThrows<JoueurNonActifException> {
            partie.joueurCourantCibleStop(c4Stop, 0)
        }

        partie.joueurCourantCibleStop(c4Stop, 2)
        assertEquals(EtatJoueur.STOP, partie.etatJoueur[2])
        assertEquals(1, partie.joueurCourant)
        assertEquals(EtatPartie.ATTENTE_CHOIX_JOUEUR, partie.etatPartie)

        partie.joueurCourantDitStop()
        assertEquals(EtatJoueur.STOP, partie.etatJoueur[1])
        assertEquals(3, partie.joueurCourant)

        partie.joueurCourantDitStop()
        assertEquals(EtatJoueur.STOP, partie.etatJoueur[3])
        assertEquals(EtatPartie.MANCHE_TERMINEE, partie.etatPartie)
    }




        /**
         * Scénario : La Carte2ndeChance sauve un joueur
         *
         * Contexte : 3 joueurs : Alice, Bob, Charlie. Score de fin de partie : 200.
         *
         * Mise en place :
         * - Alice a dans sa main : [3, 7, Carte2ndeChance]
         * - Bob a dans sa main : [1, 5, 3]
         * - Charlie a dans sa main : [2, 4, 5]
         *
         * Déroulement :
         * 1. C'est le tour d'Alice (état JOUE_ENCORE)
         * 2. Alice pioche une carte : elle tombe sur un 3 -> doublon !
         * 3. Normalement Alice passerait en PERDU
         * 4. Mais Alice a une Carte2ndeChance dans sa main -> elle est sauvée
         * 5. La Carte2ndeChance est consommée, Alice reste en JOUE_ENCORE
         * 6. C'est le tour de Bob, il pioche un 8 -> pas de doublon
         * 7. C'est le tour de Charlie, il pioche un 9 -> pas de doublon
         * 8. C'est le tour d'Alice : elle pioche un nouveau 3 -> elle perd cette fois
         *
         * Vérifications :
         * - Alice est bien en JOUE_ENCORE après le 1er doublon, et en PERDU après le 2e
         * - La Carte2ndeChance a bien été retirée de sa main
         * - Bob et Charlie ne sont pas affectés
         */
        @Test
        fun scenarioCarte2ndeChance() {

            // Mise en place des cartes de chaque joueur et de flip7
            val piochePourTest = listOf(
                CarteNum(3),
                CarteNum(1),
                CarteNum(2),
                CarteNum(7),
                CarteNum(5),
                CarteNum(4),
                Carte2ndeChance(),
                CarteNum(3),
                CarteNum(5),
                CarteNum(3),
                CarteNum(8),
                CarteNum(9),
                CarteNum(3)
            )

            val listeJoueurs = listOf(Joueur("Alice"), Joueur("Bob"), Joueur("Charlie"))

            val partie = Flip7(
                nbJoueurs = 3,
                joueurs = listeJoueurs,
                cartes = piochePourTest,
                debug = true
            )

            //Mis en place des cartes joueurs
            val c3 = partie.joueurCourantPiocheUneCarte() // Alice
            assertTrue(c3 is CarteNum && c3.valeur == 3)

            partie.joueurCourantPiocheUneCarte() // Bob
            partie.joueurCourantPiocheUneCarte() // Charlie

            partie.joueurCourantPiocheUneCarte() // Alice
            partie.joueurCourantPiocheUneCarte() // Bob
            partie.joueurCourantPiocheUneCarte() // Charlie

            val c2Chance = partie.joueurCourantPiocheUneCarte() // Alice
            partie.joueurCourantPiocheUneCarte() // Bob
            partie.joueurCourantPiocheUneCarte() // Charlie

            // Déroulement et Tests

            assertEquals(0,partie.joueurCourant)
            assertTrue( partie.main[0] != null && c2Chance in partie.main[0]!!) // carte 2ndChance dans main
            assertTrue( partie.main[0] != null && c3 in partie.main[0]!!) // carte 3 dans main

            val c3Doublons = partie.joueurCourantPiocheUneCarte() // Alice

            assertTrue(c3.equals(c3Doublons)) // carte doublons est bien une autre carte 3

            val listComp = listOf<Carte>(CarteNum(3), CarteNum(7)) // liste attendu
            assertTrue( partie.main[0] == listComp)
            assertTrue(c3Doublons is CarteNum && c3Doublons.valeur == 3)
            assertEquals(EtatJoueur.JOUE_ENCORE, partie.etatJoueur[0]) // 2nd Chance a fonctionné

            assertEquals(1,partie.joueurCourant)

            val c8 = partie.joueurCourantPiocheUneCarte() // Bob

            assertTrue(c8 is CarteNum && c8.valeur ==8)

            assertEquals(2,partie.joueurCourant) // On s'assure du bon déroulement
            assertEquals(EtatJoueur.JOUE_ENCORE, partie.etatJoueur[1])

            val c9 = partie.joueurCourantPiocheUneCarte() // Charlie

            assertTrue(c9 is CarteNum && c9.valeur == 9)
            assertEquals(EtatJoueur.JOUE_ENCORE, partie.etatJoueur[2])

            assertEquals(0,partie.joueurCourant) // On s'assure du bon déroulement

            val c3Doublons2 = partie.joueurCourantPiocheUneCarte() // Alice

            assertTrue(c3Doublons2 is CarteNum && c3Doublons2.valeur == 3) // Nouveau doublons
            assertEquals(EtatJoueur.PERDU, partie.etatJoueur[0]) // Perdu sans le 2nd chance

            assertEquals(1,partie.joueurCourant) // On s'assure du bon déroulement

        }


    /**
     * Scénario : CarteStop stoppe un joueur adverse
     *
     * Contexte : 3 joueurs : Alice, Bob, Charlie. Score de fin de partie : 200.
     *
     * Mise en place :
     * - Alice a dans sa main : [2, 5, CarteStop]
     * - Bob a dans sa main : [1, 4]
     * - Charlie a dans sa main : [3, 6]
     *
     * Déroulement :
     * 1. C'est le tour d'Alice (état JOUE_ENCORE)
     * 2. Alice pioche une CarteStop
     * 3. Alice choisit Bob comme cible
     * 4. Bob passe en état STOP -> il ne joue plus cette manche
     * 5. C'est le tour de Charlie (état JOUE_ENCORE)
     * 6. Charlie pioche un 9 -> pas de doublon, reste en JOUE_ENCORE
     *
     * Vérifications :
     * - La carte est bien une CarteStop
     * - Bob est en état STOP
     * - Charlie n'est pas affecté et reste en JOUE_ENCORE
     */
    @Test
    fun scenarioCarteStop1() {

        // Mise en place des cartes de chaque joueur et de flip7
        val piochePourTest = listOf(
            CarteNum(2),
            CarteNum(1),
            CarteNum(3),
            CarteNum(5),
            CarteNum(4),
            CarteNum(6),
            CarteStop(),
            CarteNum(9)
        )

        val listeJoueurs = listOf(Joueur("Alice"), Joueur("Bob"), Joueur("Charlie"))

        val partie = Flip7(
            nbJoueurs = 3,
            joueurs = listeJoueurs,
            cartes = piochePourTest,
            debug = true
        )

        // Mise en place des cartes
        val c2 = partie.joueurCourantPiocheUneCarte() // Alice
        partie.joueurCourantPiocheUneCarte() // Bob
        partie.joueurCourantPiocheUneCarte() // Charlie

        partie.joueurCourantPiocheUneCarte() // Alice
        partie.joueurCourantPiocheUneCarte() // Bob
        partie.joueurCourantPiocheUneCarte() // Charlie

        // Déroulements et Tests
        val cS = partie.joueurCourantPiocheUneCarte() // Alice

        assertTrue(cS is CarteStop)
        assertEquals(EtatPartie.ATTENTE_CIBLE_STOP, partie.etatPartie)

        assertThrows <CarteInvalideException>{ partie.joueurCourantCibleStop(c2, 1) } // Ici si la carte n'est pas la bonne alors elle doit renvoyer une erreur

        partie.joueurCourantCibleStop(cS, 1)
        assertEquals(EtatJoueur.JOUE_ENCORE, partie.etatJoueur[2]) // V
        assertEquals(EtatJoueur.JOUE_ENCORE, partie.etatJoueur[0]) // V
        assertEquals(EtatJoueur.STOP, partie.etatJoueur[1]) // On vérifie si l'état des joueurs est correcte
        assertEquals(2, partie.joueurCourant) // On s'assure du bon déroulement

        partie.joueurCourantPiocheUneCarte() // Charlie
        assertEquals(EtatJoueur.JOUE_ENCORE, partie.etatJoueur[2])
        assertEquals(0, partie.joueurCourant) // On s'assure du bon déroulement

    }
    /**
     * Scénario : Carte3aLaSuite force un joueur à jouer 3 cartes de suite
     *
     * Contexte : 3 joueurs : Alice, Bob, Charlie. Score de fin de partie : 200.
     *
     * Mise en place :
     * - Alice a dans sa main : [2, 5, Carte3aLaSuite]
     * - Bob a dans sa main : [1, 4]
     * - Charlie a dans sa main : [3, 6]
     *
     * Déroulement :
     * 1. C'est le tour d'Alice (état JOUE_ENCORE)
     * 2. Alice pioche une Carte3aLaSuite
     * 3. Alice choisit Bob comme cible
     * 4. Bob doit jouer 3 cartes de suite
     * 5. Bob pioche un 7 -> pas de doublon, reste en JOUE_ENCORE
     * 6. Bob pioche un 8 -> pas de doublon, reste en JOUE_ENCORE
     * 7. Bob pioche un 9 -> pas de doublon, reste en JOUE_ENCORE
     * 8. C'est le tour de Bob (état JOUE_ENCORE)
     * 9. Bob pioche un 10 -> pas de doublons, reste en JOUE_ENCORE
     * 10. C'est le tour de Charlie (état JOUE_ENCORE)
     * 11. Charlie pioche un 10 -> pas de doublon, reste en JOUE_ENCORE
     *
     * Vérifications :
     * - La carte est bien une Carte3aLaSuite
     * - Bob a bien joué 3 cartes de suite
     * - Charlie n'est pas affecté et reste en JOUE_ENCORE
     */
    @Test
    fun scenarioCarte3aLaSuite() {

        // Mise en place des cartes de chaque joueur et de flip7
        val piochePourTest = listOf(
            CarteNum(2),
            CarteNum(1),
            CarteNum(3),
            CarteNum(5),
            CarteNum(4),
            CarteNum(6),
            Carte3aLaSuite(),
            CarteNum(7),
            CarteNum(8),
            CarteNum(9),
            CarteNum(10),
            CarteNum(10)
        )

        val listeJoueurs = listOf(Joueur("Alice"), Joueur("Bob"), Joueur("Charlie"))

        val partie = Flip7(
            nbJoueurs = 3,
            joueurs = listeJoueurs,
            cartes = piochePourTest,
            debug = true
        )

        // Mise en place des cartes
        val c2 = partie.joueurCourantPiocheUneCarte() // Alice
        partie.joueurCourantPiocheUneCarte() // Bob
        partie.joueurCourantPiocheUneCarte() // Charlie

        partie.joueurCourantPiocheUneCarte() // Alice
        partie.joueurCourantPiocheUneCarte() // Bob
        partie.joueurCourantPiocheUneCarte() // Charlie

        // Déroulements et Tests

        val c3ALaSuite =  partie.joueurCourantPiocheUneCarte() // Alice

        assertTrue(c3ALaSuite is Carte3aLaSuite)
        assertEquals(EtatPartie.ATTENTE_CIBLE_3SUITE, partie.etatPartie)

        assertThrows <CarteInvalideException> {  partie.joueurCourantCible3aLaSuite(c2, 1)}

        assertEquals(2, partie.main[1]?.size)
        val cList = partie.joueurCourantCible3aLaSuite(c3ALaSuite, 1)
        assertEquals(2+1+cList.size, partie.main[1]?.size) // V
        assertEquals(6, partie.main[1]?.size) // On s'assure que le joueur a bien reçu les cartes

        assertEquals(EtatJoueur.JOUE_ENCORE, partie.etatJoueur[0]) // V
        assertEquals(EtatJoueur.JOUE_ENCORE, partie.etatJoueur[1]) // V
        assertEquals(EtatJoueur.JOUE_ENCORE, partie.etatJoueur[2]) // On vérifie les états

        assertEquals(1, partie.joueurCourant)
        partie.joueurCourantPiocheUneCarte() // Bob

        assertEquals(EtatJoueur.JOUE_ENCORE, partie.etatJoueur[1])
        assertEquals(2, partie.joueurCourant)

        partie.joueurCourantPiocheUneCarte() // Charlie

        assertEquals(EtatJoueur.JOUE_ENCORE, partie.etatJoueur[1])
        assertEquals(0, partie.joueurCourant)

    }

    /**
     * Scénario : Carte3aLaSuite force un joueur à jouer 3 cartes de suite
     *
     * Contexte : 3 joueurs : Alice, Bob, Charlie. Score de fin de partie : 200.
     *
     * Mise en place :
     * - Alice a dans sa main : [2, 5, Carte3aLaSuite]
     * - Bob a dans sa main : [1, 4]
     * - Charlie a dans sa main : [3, 6]
     *
     * Déroulement :
     * 1. C'est le tour d'Alice (état JOUE_ENCORE)
     * 2. Alice pioche une Carte3aLaSuite
     * 3. Alice choisit Bob comme cible
     * 4. Bob doit jouer 3 cartes de suite
     * 5. Bob pioche un 7 -> pas de doublon, reste en JOUE_ENCORE
     * 6. Bob pioche un 1 -> doublon, Passe en PERDU
     * 7. C'est le tour de Charlie (état JOUE_ENCORE)
     * 8. Charlie pioche un 10 -> pas de doublon, reste en JOUE_ENCORE
     *
     * Vérifications :
     * - La carte est bien une Carte3aLaSuite
     * - Bob a bien joué 3 cartes de suite
     * - Bob est en PERDU
     * - Charlie n'est pas affecté et reste en JOUE_ENCORE
     */
    @Test
    fun scenarioCarte3aLaSuiteDoublon() {

        // Mise en place des cartes de chaque joueur et de flip7
        val piochePourTest = listOf(
            CarteNum(2),
            CarteNum(1),
            CarteNum(3),
            CarteNum(5),
            CarteNum(4),
            CarteNum(6),
            Carte3aLaSuite(),
            CarteNum(7),
            CarteNum(1),
            CarteNum(10)
        )

        val listeJoueurs = listOf(Joueur("Alice"), Joueur("Bob"), Joueur("Charlie"))

        val partie = Flip7(
            nbJoueurs = 3,
            joueurs = listeJoueurs,
            cartes = piochePourTest,
            debug = true
        )

        // Mise en place des cartes
        val c2 = partie.joueurCourantPiocheUneCarte() // Alice
        partie.joueurCourantPiocheUneCarte() // Bob
        partie.joueurCourantPiocheUneCarte() // Charlie

        partie.joueurCourantPiocheUneCarte() // Alice
        partie.joueurCourantPiocheUneCarte() // Bob
        partie.joueurCourantPiocheUneCarte() // Charlie

        // Déroulements et Tests

        val c3ALaSuite =  partie.joueurCourantPiocheUneCarte() // Alice

        assertTrue(c3ALaSuite is Carte3aLaSuite)
        assertEquals(EtatPartie.ATTENTE_CIBLE_3SUITE, partie.etatPartie)

        assertThrows <CarteInvalideException> {  partie.joueurCourantCible3aLaSuite(c2, 1)}

        assertEquals(2, partie.main[1]?.size)
        val cList = partie.joueurCourantCible3aLaSuite(c3ALaSuite, 1)
        assertEquals(2+1+cList.size, partie.main[1]?.size)
        assertEquals(5, partie.main[1]?.size) // On vérifie que le joueur a reçu le nombre correcte après avoir reçu un doublons. Le doublons reste et sera détecter

        assertEquals(EtatJoueur.JOUE_ENCORE, partie.etatJoueur[0]) // V
        assertEquals(EtatJoueur.PERDU, partie.etatJoueur[1]) // V
        assertEquals(EtatJoueur.JOUE_ENCORE, partie.etatJoueur[2]) // On vérifie les états

        assertEquals(2, partie.joueurCourant)
        partie.joueurCourantPiocheUneCarte() // Bob

        assertEquals(EtatJoueur.JOUE_ENCORE, partie.etatJoueur[2])
        assertEquals(0, partie.joueurCourant)

    }
}



