package utility

import iut.info1.flip7.IJoueur

class JoueurBot(private var nom : String): IJoueur {


    override fun donneNom(): String {
        return nom
    }

    fun changerNom(nouveauNom : String) {
        nom = nouveauNom
    }
}