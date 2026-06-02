# Jeu des Formes Généreuses — Patrons de Conception

Application interactive en Java (Swing) développée autour de plusieurs **patrons de conception orientés objet** : l'utilisateur manipule des formes géométriques (cercles, rectangles, groupes de formes) sur un plateau en évitant des obstacles et en optimisant l'aire couverte.

> **Contexte académique :** Projet réalisé en Master 1 Informatique à l'Université de Caen Normandie (Janvier 2026 – Juin 2026).

---

## Patrons de conception mis en œuvre

- **MVC & Observer** (`livraison/src/mvc/`) : séparation modèle (`Jeu` héritant de `AbstractModeleEcoutable`), vues (`VueJeu`, `VueInfos`, `JeuGUI`) et contrôleur (`ControleurPlacementPieces`).
- **Command (Undo / Redo)** (`livraison/src/Command/`) : gestionnaire d'historique (`CommandHandler`) et commandes réversibles (`OperationCommand`, `CercleCreateCommand`, `RectCreateCommand`, `MoveCommand`, `SuppCommand`).
- **State** (`livraison/src/optionsMode/`) : gestion des modes d'interaction (`Mode`, `ModePlacement`, `ModeCercle`, `ModeRectangle`, `ModeMove`, `ModeSupp`).
- **Strategy** (`livraison/src/StrategyPlacement/`) : stratégies interchangeables de placement des obstacles/formes (`StrategyPlacement`, `RandomStrategyPlacement`, `PreparedStrategyPlacement`, `FileStrategyPlacement`).
- **Composite** (`livraison/src/forme/`) : hiérarchie uniforme entre formes simples (`Cercle`, `Rectangle`) et groupes (`GroupeFormes`).

---

## Structure du dépôt

- `livraison/src/` : code source Java organisé par package et script de compilation `run.sh`.
- `livraison/dist/JeuDeFormes.jar` : archive exécutable livrée.
- `livraison/doc/` : documentation Javadoc.
- `livraison/repertoire/` : rapport de projet (`Patrons_de_conceptions___Jeu_des_formes.pdf`).

---

## Compilation et exécution

```bash
# Exécuter le JAR directement
java -jar livraison/dist/JeuDeFormes.jar

# Ou compiler depuis livraison/src
cd livraison
javac -d build $(find src -name "*.java")
java -cp build mvc.Main
```

---

## Auteurs

- **Valentin Bellanger** ([@PegazeusDrong](https://github.com/PegazeusDrong))
- **Valentin Lechartier** ([@Lecvall](https://github.com/Lecvall))
