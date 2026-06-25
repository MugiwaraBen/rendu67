# Rapport : Maquette

## 1. Introduction et Écran d'Accueil

La maquette permet de visualiser l'interface avant de commencer à coder. Cela permet de définir notre direction artistique et de savoir précisément à l'avance ce que nous devons développer.

Au lancement du jeu, l'utilisateur arrive sur l'écran principal où il peut cliquer sur 4 boutons : le bouton **Quitter**, le bouton **Commencer une partie**, le bouton **Règles** et le bouton **Crédits**.

- **Bouton Quitter :** Au clic, le programme s'arrête.
- **Bouton Commencer une partie :** Au clic, l'utilisateur sera redirgé vers la vue de paramétrage (voir Section 3).
- **Bouton Règles :** Au clic, l'utilisateur sera redirgé vers l'écran des règles (voir Section 2).
- **Bouton Crédits :** Au clic, l'utilisateur sera redirgé vers l'écran des crédits (voir Section 6).

![Écran Principal](EcranPrincipale.png)
![Écran Introduction Diagramme](Ecran_Intro_Graphe.png)

---

## 2. Écran des Règles

Cet écran affiche les règles du jeu et contient un bouton de retour qui permettra de revenir à l'écran principal.

![Écran Règles](EcranRegle.png)
![Écran Règles Diagramme](Ecran_Regle_Graphe.png)

---

## 3. Configuration et Modes de Jeu

Notre vue de paramétrage permettra de configurer la partie. Le jeu intègrera 3 configurations de jeu en position fixe (2, 3 et 4 joueurs). La taille de la fenêtre doit rester identique avant, pendant et après le développement de l'application pour garantir la cohérence visuelle.

![Écran Paramètres](EcranParamatre.png)

### 3.1. Mode 2 Joueurs

![Écran Jeu - 2 Joueurs](EcranJeu2Joueurs.png)
![Écran Jeu - 2 Joueurs Diagramme](Ecran_Jeu_2J_Graphe.png)

### 3.2. Mode 3 Joueurs

![Écran Jeu - 3 Joueurs](EcranJeu3Joueurs.png)
![Écran Jeu - 3 Joueurs Diagramme](Ecran_Jeu_3J_Graphe.png)

### 3.3. Mode 4 Joueurs

![Écran Jeu - 4 Joueurs](EcranJeu4Joueurs.png)
![Écran Jeu - 4 Joueurs Diagramme](Ecran_Jeu_4J_Graphe.png)

---

## 4. Contours et Éléments Visuels

En prenant en entrée une image et d'autres paramètres spécifiques, ce module permet de générer une image dotée d'un contour (outline) net pour les éléments du jeu.

![Analyse des Contours - Outlined Image](OutlinedImage_Graphe.png)

---

## 5. PopUp Fin de manche/partie et pause 

Il s'agit d'une classe superposée conçue pour s'afficher par-dessus l'interface de jeu. Elle gère trois états distincts : la pause en cours de partie, la fin d'une manche, et la fin définitive de la partie avec l'affichage du classement des joueurs.

### 5.1. Menu Pause
![Écran PopUp Pause](EcranPopUpPause.png)

### 5.2. Fin de Manche
![Écran PopUp Fin de Manche](EcranPopUpFinManche.png)

### 5.3. Fin de Partie et Classement
![Écran PopUp Fin de Partie](EcranPopUpFinPartie.png)
![Diagramme PopUp Scene](PopUpScene.png)

---

## 6. Crédits

L'écran des crédits liste l'ensemble des contributeurs ayant participé au projet.

![Écran Crédits](EcranCredit.png)
![Écran Crédits Diagramme](Ecran_Credit_Graphe.png)

---

## 7. Conclusion

La réalisation de cette maquette complète et de ses diagrammes associés fournit une feuille de route claire pour l'étape de développement. En fixant dès à présent la direction artistique, les dimensions de l'interface et l'agencement des différents modes de jeu (de 2 à 4 joueurs), nous assurons une transition fluide vers le codage de l'application tout en minimisant les risques d'erreurs d'ergonomie.