# Analyse de testabilité — Projet Flip7

## 1. Observabilité

### Cartes spéciales (`Carte2ndeChance`, `Carte3aLaSuite`, `CarteStop`)
- Les méthodes de type `estCarte*()` retournent des valeurs booléennes claires, ce qui rend l’état logique de la carte immédiatement observable.
- La méthode `toString()` est présente sur chaque classe pour fournir une représentation textuelle facilement vérifiable lors des assertions.
- L'attribut de base `valeur: Int` est défini en `{readOnly}` sur la classe mère `Carte`, permettant une observation directe de la puissance ou de l'index de la carte.

### `CarteNum`, `CarteBonusPlus` et `CarteBonusMultipliee`
- La propriété `valeur` est directement accessible en lecture seule (`{readOnly}`), permettant un contrôle visuel et un calcul algorithmique immédiat de la valeur numérique ou du facteur multiplicateur de la carte.
- L'implémentation des méthodes `equals()` et `toString()` fournit des types de retour simples et standardisés, parfaits pour valider l'égalité d'état et la conformité des cartes piochées ou jouées dans les tests unitaires.

### `Flip7`
- Les attributs critiques de contrôle du jeu comme `etatPartie`, `joueurCourant`, et la structure `main` (mains des joueurs) possèdent tous le modificateur `{readOnly}`, ce qui permet d'observer l'état global du jeu en continu.
- Le suivi des scores individuels (`score`) et des statuts des participants (`etatJoueur`) se fait via des structures de type `Map` exposées en `{readOnly}`, facilitant les vérifications après chaque action de jeu.
- L'état interne ainsi que l'ordre des cartes au sein de la pioche sont masqués ; seule la propriété numérique `taillePioche: Int` est observable directement. L'ordre n'est vérifiable qu'en consommant les cartes via `joueurCourantPiocheUneCarte()` ou via l'activation du paramètre `debug`.

### `OutilsCarte`
- Toutes les méthodes métier de son interface (`calculScore`, `estFlip7`) prennent des listes en entrée et retournent des types de base standardisés (`Int`, `Boolean`), rendant les résultats des algorithmes parfaitement observables.

### Exceptions
- La majorité des exceptions spécialisées du projet encapsulent un attribut textuel explicite (`message: String`) permettant d'observer et de valider précisément la cause du rejet du traitement.

---

## 2. Contrôlabilité

### Cartes spéciales (`Carte2ndeChance`, `Carte3aLaSuite`, `CarteStop`)
- Les constructeurs `<create>` sont définis sans aucun paramètre d'entrée, ce qui rend ces objets extrêmement simples à instancier à n'importe quel moment du cycle de test.
- Ces classes ne possèdent aucune dépendance vers d'autres entités complexes du système, assurant un contrôle total de leur comportement.

### `CarteNum`, `CarteBonusPlus` et `CarteBonusMultipliee`
- Leurs constructeurs imposent de configurer une valeur précise en paramètre avec des contraintes définies par l'UML, ce qui permet de configurer, tester et valider facilement les cas limites de chaque type de bonus ou de chiffre.

### `Flip7`
- Le constructeur permet d'injecter une liste de cartes prédéfinie (`cartes : List<Carte>`), offrant la possibilité de fixer l'ordonnancement de la pioche pour reproduire fidèlement des scénarios de jeu spécifiques.
- L'injection de l'interface `outilsCarte: IOutilsCarte` permet de substituer l'implémentation par un bouchon (*stub*) ou un simulacre (*mock*) pour court-circuiter les règles de calcul et forcer des situations de test.
- La configuration initiale nécessite cependant la mise en place de nombreux objets interdépendants (`nbJoueurs`, une liste de `IJoueur`, les instances de `Carte`), augmentant l'effort de configuration initial du test.
- Les associations d'états (`Map<Int, EtatJoueur>`) étant en lecture seule, il est impossible de forcer un joueur dans l'état `STOP` ou `PERDU` à la volée sans rejouer toute la séquence d'actions qui mène à cet état.

### `OutilsCarte`
- La contrôlabilité est forte car ses opérations s'exécutent de manière pure : elles reçoivent une collection autonome de cartes (`main: List<Carte>`) et n'ont pas besoin d'un environnement de jeu complet pour être testées unitairement.

### Exceptions
- Très faciles à déclencher unitairement en fournissant des structures de données invalides aux méthodes (ex: une main incorrecte à `OutilsCarte` ou des configurations interdites à `Flip7`).

---

## 3. Disponibilité

- Le diagramme de classes d'architecture est fourni via le fichier PlantUML, la structure globale, les signatures de méthodes et les types de données sont donc documentés.
- Les énumérations d'états du jeu (`EtatPartie`, `EtatJoueur`) sont spécifiées, documentant formellement le comportement attendu du cycle de vie d'une partie.
- L'ensemble des sous-classes de cartes et des exceptions métier est modélisé et disponible pour l'instanciation au sein du framework de test.
- La spécification algorithmique fine de la classe maîtresse `Flip7` (le code interne de ses méthodes) n'est pas détaillée dans le modèle de conception, ce qui limite la possibilité de concevoir immédiatement des tests structurels (boîte blanche) sans le code source final.

---

## 4. Stabilité

- Les classes de base comme les types de `Carte` possèdent des responsabilités uniques et bien isolées, limitant grandement les risques de modifications en cascade.
- Les classes d'exceptions sont hautement stables puisqu'elles ne font que matérialiser des signaux d'erreurs métiers figés.
- La classe `Flip7` est le point central de l'application. Elle est fortement couplée à `IJoueur`, `Carte`, `EtatPartie` et `IOutilsCarte`, ce qui signifie que toute modification de ses règles métiers ou du graphe de flot de contrôle impactera l'ensemble de la suite de tests de scénarios.
- L'architecture isole correctement la classe `OutilsCarte` derrière une interface `IOutilsCarte`, protégeant ainsi l'implémentation des algorithmes de calculs de bonus des instabilités de la classe principale `Flip7`.

---

## Tableau récapitulatif

| Classe                  | Observabilité | Contrôlabilité | Disponibilité | Stabilité |
|-------------------------|:---:|:---:|:---:|:---:|
| `Carte2ndeChance`       | Bonne | Bonne | Bonne | Bonne |
| `Carte3aLaSuite`        | Bonne | Bonne | Bonne | Bonne |
| `CarteStop`             | Bonne | Bonne | Bonne | Bonne |
| `CarteNum`              | Bonne | Bonne | Bonne | Bonne |
| `CarteBonusPlus`        | Bonne | Bonne | Bonne | Bonne |
| `CarteBonusMultipliee`  | Bonne | Bonne | Bonne | Bonne |
| `OutilsCarte`           | Bonne | Bonne | Bonne | Moyenne |
| `Flip7`                 | Moyenne | Moyenne | Moyenne | Moyenne |
| Exceptions              | Bonne | Bonne | Bonne | Bonne |

---

## Conclusion

Les classes représentant les entités de base (les cartes spéciales, numériques et bonus) affichent la meilleure testabilité du projet car elles sont simples, isolées et sans effets de bord. À l'inverse, la classe principale `Flip7` concentre la complexité de l'application. L'intégration de mécanismes d'injection de dépendances au niveau de son constructeur (comme le passage d'une liste fixe de cartes et d'outils interchangeables) s'avère essentielle pour contourner le masquage de la pioche et garantir la reproductibilité complète des scénarios de test.