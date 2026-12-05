# R304 TP7 Révisions : Décorateur, Bridge et refactoring

Mikal Ziane — BUT Informatique — 2026–2027

Durée : 3 heures. Thèmes : pattern Décorateur, pattern Bridge, refactoring et principes SOLID. Ce TP est inspiré du DST 2021–2022.

## Démarrage

Mettez à jour votre clone du dépôt R304, puis ouvrez `TP7/pom.xml` dans IntelliJ IDEA comme aux TP précédents. Vous devez voir les trois exercices `decorateur`, `bridge` et `refactoring`. Lancez `VoitureTest`, `CommandeTest` et `ParcTest` : les trois tests doivent réussir. Validez (commit) votre travail sur votre dépôt personnel à la fin de chaque exercice.

## Exercice 1 : pattern Décorateur

Le code de cet exercice est dans le dossier `decorateur`.

Le code fourni gère la consommation de voitures et, plus généralement, de véhicules qui ont un réservoir de carburant. On souhaite faciliter l’ajout de différents types d’équipements sur ces véhicules, et éventuellement de plusieurs équipements sur le même véhicule. Chaque équipement peut changer la consommation, la capacité totale du réservoir (par exemple en ajoutant un réservoir complémentaire), ou les deux.

L’ajout d’un ou de plusieurs équipements sur un véhicule doit être possible sans changer la classe du véhicule, ici la classe `Voiture`. Le pattern Décorateur a donc été choisi. Vous devez l’appliquer pour ajouter deux types d’équipements :

- un réservoir de GPL, qui ajoute un certain nombre de litres de carburant, différent pour chaque réservoir, et qui ne change pas la consommation ;
- une climatisation, qui augmente la consommation de 10 % : elle la multiplie par 1,1.

**Action 1.** **Écrivez** le code de votre solution, en définissant bien les paquetages. Votre solution comporte exactement trois nouvelles classes : `GPL`, `Clim` et un décorateur abstrait, qui factorise le code commun à `GPL` et à `Clim`. Ne changez absolument rien aux classes ni à l’interface existantes.

**Action 2.** **Complétez** le test de la classe `VoitureTest` par deux vérifications. La première ajoute un réservoir de GPL de 20 litres à la voiture `v`. Elle vérifie que le réservoir total passe à 50 litres, et que la consommation reste de 10,0 litres. La seconde ajoute ensuite une climatisation à cette même voiture, déjà équipée du réservoir de GPL. Elle vérifie que le réservoir total reste de 50 litres, et que la consommation passe à 11,0 litres.

## Exercice 2 : pattern Bridge

Le code de cet exercice est dans le dossier `bridge`.

Le code fourni calcule le montant final d’une commande. Une réduction de 10 % est appliquée au montant initial des commandes d’au moins 100 €. Cette réduction est aussi accordée aux clients fidèles, quel que soit le montant de leur commande.

La formule de calcul des réductions va évoluer.

**Action 3.** **Appliquez** le pattern Bridge pour faciliter cette évolution. **Ôtez** les créations d’instances indésirables par injection de dépendance.

**Action 4.** **Adaptez** la classe `CommandeTest` à votre solution, sans changer les montants qu’elle vérifie. **Vérifiez** que le test réussit.

## Exercice 3 : refactoring et principes SOLID

Le code de cet exercice est dans le dossier `refactoring`.

Le code fourni gère un parc de véhicules. Il calcule l’autonomie totale du parc, qui est la somme des autonomies de tous ses véhicules.

Pour le moment, le parc ne prend en compte que deux types de véhicules. On souhaite accueillir très bientôt d’autres types de véhicules, avec un effort de maintenance minimal. Par ailleurs, d’immenses terrains ont été acquis : un parc ne doit plus être limité à deux véhicules, mais doit pouvoir en accueillir un nombre quelconque.

**Action 5.** **Exprimez** en français une contrainte de couplage qui résume les objectifs de maintenance énoncés ci-dessus.

**Action 6.** **Faites** le diagramme de l’architecture actuelle, en montrant ce qui ne respecte pas la contrainte de couplage.

**Action 7.** **Proposez** le diagramme d’une architecture qui respecte cette contrainte. N’oubliez ni les paquetages ni les dépendances.

**Action 8.** **Remaniez** le code fourni pour faire respecter cette contrainte. Modifiez aussi le code pour qu’un parc puisse stocker un nombre quelconque de véhicules, dans une `ArrayList`, et non plus deux au maximum. Aucune dépendance interdite ne doit subsister. Les trois classes `Parc`, `Voiture` et `VoitureHybride` peuvent être modifiées. Dans la classe de tests, `ParcTest`, seuls les imports et le type déclaré des variables peuvent changer : le test doit créer le même parc et vérifier la même autonomie.
