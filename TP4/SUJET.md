# R304 TP4 Séparer les interfaces et ôter les dépendances nuisibles

Mikal Ziane — BUT Informatique — 2026–2027

Durée : 3 heures. Thèmes : Interface Segregation Principle (ISP), refactoring pour ôter des dépendances nuisibles.

## Démarrage

Mettez à jour votre clone du dépôt R304, puis ouvrez `TP4/pom.xml` dans IntelliJ IDEA comme aux TP précédents. Vous devez voir les deux exercices `vente` et `population`. Lancez `VenteTest`, `RegionTest` et `VilleTest` : les trois tests doivent réussir. Validez (commit) votre travail sur votre dépôt personnel à la fin de chaque exercice.

## Exercice 1 : Interface Segregation Principle

Le code de cet exercice est dans le dossier `vente`.

Le problème concerne les classes `Client` et `Fournisseur`, qui n’ont pas besoin de certaines méthodes de l’interface `IContact`. Le risque est de débiter par erreur un fournisseur, ou de payer par erreur un client. Il faut aussi éviter les méthodes qui retournent des pointeurs nuls.

**Action 1.** **Remaniez** le code pour que les classes `Client` et `Fournisseur` n’implémentent que les méthodes nécessaires. La classe `Vente` ne doit pas dépendre de classes concrètes. Pour cet exercice, vous pouvez modifier, aussi peu que possible, les tests et la partie publique des classes et des interfaces.

**Action 2.** **Définissez** et **testez** une classe `ClientFournisseur`.

**Action 3.** **Factorisez** le code commun aux classes `Client`, `Fournisseur` et `ClientFournisseur`.

## Exercice 2 : redécouvrir le pattern Composite à partir du méta-principe HiDE

Cet exercice demande aussi un autre arbitrage pour le principe ISP. Son code est dans le dossier `population`.

Ce code vise, à terme, à effectuer certaines simulations concernant la population de différents territoires. Pour le moment, il y a deux sortes de territoires, les régions et les villes, mais il doit être possible d’en ajouter facilement. Par ailleurs, dans le code actuel, les régions ne peuvent contenir que des villes. On veut pourtant pouvoir fusionner des régions, ce qui revient à ce que la plus peuplée contienne la moins peuplée.

Il est très fréquent que des objets soient organisés en hiérarchies récursives de ce genre. Une difficulté pour le code client de telles classes est que la hiérarchie est complexe : le code client risque de contenir beaucoup de cas particuliers s’il n’est pas générique. De plus, la hiérarchie peut changer. On peut ajouter de nouvelles classes ou modifier les règles de composition, comme on vient de le faire avec la règle qui permet à une région d’en contenir une autre. On voudrait donc pouvoir utiliser ces classes sans se préoccuper de la structure de la hiérarchie, c’est-à-dire pouvoir écrire du code générique qui n’ait pas à être modifié quand la hiérarchie change.

En plus du code client, il faut, pour une fois, améliorer aussi le code des classes dites concrètes, et notamment des classes dites composites, comme `Region`, dont les instances incluent des objets qui peuvent être de différentes classes. Dans cet exercice, il faut donc aussi empêcher la classe `Region` de faire des cas particuliers, et veiller, à travers une contrainte de couplage, à ce qu’elle ne dépende pas des différentes classes concrètes.

Pour résoudre ce type de problème d’architecture logicielle, on utilise typiquement le design pattern Composite. Toutefois, il est possible de retomber sur certains design patterns en suivant les principes SOLID, ou le méta-principe HiDE. C’est ce que nous allons tenter de faire dans cet exercice.

**Action 4.** **Écrivez** en langage naturel une contrainte de couplage qui traduise les objectifs de conception explicités dans les paragraphes précédents : il faut cacher quoi de quoi ?

**Action 5.** **Ajoutez** une classe `Simulation` pour fusionner deux régions. Cette classe aura une seule méthode pour le moment : `fusionner`. La classe `Region` doit permettre l’ajout d’une région. **Ajoutez** un test unitaire pour vérifier qu’on peut fusionner la région IDF et le 93, en reprenant comme point de départ le test de la classe `Region`.

**Ôtez** du même coup les dépendances interdites par la contrainte de couplage. En créant une interface, vous devez arbitrer le principe ISP différemment que lors de l’exercice 1. En effet, ici, la priorité est que l’on puisse traiter aussi uniformément que possible toutes les sortes de territoires.
