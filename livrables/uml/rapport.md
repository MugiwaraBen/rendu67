
# Rapport UML


![detaille.png](detaille.png)


## Party

Pour la classe Party, on s'est dit qu'elle allait avoir 2 méthodes (une pour chaque manche et l'autre pour vérifier si la partie a fini) et une liaison avec des joueurs, une Pile (Stack) et une Défausse (Discard).


## Heap

Heap est une classe abstraite représentant un conteneur de cartes, elle est implémentée sous 3 formes, une pour le deck d'un joueur, une pour la défausse et une pour la pile. Elle implémente quelques méthodes de base, comme add et remove.


## Player

La classe Player possède un nom, son score personnel et le nombre de changements disponibles. ils sont tous en lecture seuls pour faciliter la compréhension dans le code. Ensuite, on a ajouté 4 méthodes setScore, AddScore, SetSecondChance et SetSecondChange. Add... permet de faire un incrément de 1, et le set... permet d'initier une valeur.


## Card 

Card est une classe abstraite qui est le père des différentes cartes, elle contient apply() qui est exécuté quand on veut appliquer le changement d'une carte (comme un stop qui fait une alerte et bloque quelqu'un), dans CardNumber, il y a Value qui enregistrera la valeur de la carte, si la carte est une carte bonus, la valeur sera en négatif afin d'éviter les problèmes de doublons incorrectes. Si on l'a fait, c'est pour pouvoir initier le nombre de cartes avec des valeurs différentes à chaque itération

## CardEffect

C'est une class abstraite réalisé dans le but de séparer les CardNumber des autres objets Card

# Déroulé d'une partie dans l'idéal302


Une boucle s'exécutera avec une variable Party auquel on appelera la méthode round() pour chaque tour de boucle. La condition d'arret de la boucle est quand la methode hasAPlayerFinished() renvoie un objet Player. Si la pile (Stack) est vide, on la rempli via la méthode refill auquelle on passera les cartes contenu dans la défausse (Discard, via la méthode get).