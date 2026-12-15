# Patron Decorator (Décorateur)

## Intention
Attacher dynamiquement des responsabilités supplémentaires à un objet, comme alternative souple à l'héritage.

## Participants
- **ComposantAbstrait (`Widget`)** : interface commune des objets décorables et des décorateurs.
- **ComposantConcret (`TextView`)** : objet de base à décorer.
- **Decorateur (`Decorateur`)** : classe abstraite contenant une référence vers un `Widget` et déléguant l'affichage.
- **DecorateurConcret (`ScrollBar`, `Border`, `HorizontalScrollBar`, `VerticalScrollBar`, `Luminosity`)** : ajoutent des comportements.

## Exemple du cours
Fenêtre texte simple décorée dynamiquement par une barre de défilement puis une bordure.

## Exemple modifié
Ajout de `HorizontalScrollBar`, `VerticalScrollBar` et `Luminosity` (augmentation/diminution). Les décorateurs se composent dynamiquement sans modifier `TextView` ni `Widget`.

## Analyse
Le Decorator convient car les options (défilement, bordure, luminosité) sont combinables à l'exécution. L'empilement de décorateurs évite la multiplication de sous-classes par combinaison.
