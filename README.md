# CineBox

## Présentation

CineBox est un projet réalisé dans le cadre de notre BUT Informatique à l'IUT d'Orsay. C'est une application Java qui permet de gérer ses films et séries, de leur attribuer des notes, de partager des critiques et de suivre d'autres utilisateurs.

## Fonctionnalités

Avec CineBox, il est possible de :
- Consulter des films et des séries.
- Noter les médias et consulter leur moyenne.
- Rédiger des critiques.
- Créer ses propres listes et y ajouter ou supprimer des médias.
- Suivre d'autres utilisateurs et consulter leurs listes.
- Sauvegarder ses données.

## Organisation du projet

Le code est réparti en plusieurs packages :
- `modeles` : les classes qui représentent les données de l'application.
- `vues` : les différentes interfaces graphiques réalisées avec Java Swing.
- `controleurs` : les classes qui gèrent les actions de l'utilisateur.

Nous avons notamment utilisé le patron Observer pour mettre à jour certaines parties de l'interface lorsque les données changent.

## Technologies utilisées

- Java
- Java Swing
- Git / GitLab

## Tests

Des tests unitaires permettent de vérifier le fonctionnement de plusieurs fonctionnalités, notamment la gestion des films, des séries, des listes et des abonnements.



Comment ouvrir le projet sur Eclipse ?

Cloner le dépôt Git : git clone https://git.iut-orsay.fr/coukil/s2-sae-dev-app-gh4.git
Ouvrir Eclipse
Aller dans : File > Open Projects
Sélectionner le dossier du projet

Lancer les tests unitaires

Vérifier que le dossier test est bien ajouté au projet. Si ce n'est pas le cas, l'ajouter.
Activer les assertions Java : aller dans Run > Run Configurations > Arguments.
Dans VM Arguments, ajouter : -ea
Lancer les tests en ouvrant une classe de test(ex : MediaTest.java) puis Run
