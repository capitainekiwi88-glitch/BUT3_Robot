## Group members :
- capitainekiwi88-glitch => Fatih TOPAL
- FrEyEur => Thomas FREY
- oeevan => Evan STILLE
- sims995963 => Simon FEISTHAUER

## Sujet : 
- Créer un projet JAVA "**Robot**".
- Créer une classe Robot & Grille
- Initialiser la grille (nb_lignes, nb_colonnes)
- Placer le robot sur une case de la grille
- Déplacer le robot de 1 case en 1 case (droite, gauche, haut, bas)
- Vérifier que le déplacement est autorisé
- Tester **JUnit**

## Tests unitaires

Les tests unitaires sont écrits avec **JUnit 5** et se trouvent dans `Robot/test/modele`.
Ils couvrent les classes `Case`, `Robot` et `Grille` : création des objets, coordonnées valides et invalides, dimensions de la grille, position initiale du robot, déplacements dans les quatre directions, limites et déplacements successifs.

Pour lancer tous les tests depuis la racine du projet, avec Java 21 et Maven installés :

```bash
mvn test
```

Le rapport d'exécution est généré dans `target/surefire-reports`.
