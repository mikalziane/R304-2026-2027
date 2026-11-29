# R304 TP6 Patterns Template Method et State

M. Ouziri et M. Ziane — BUT Informatique — 2026–2027

Durée : 3 heures. Thèmes : design patterns Template Method et State.

## Démarrage

Mettez à jour votre clone du dépôt R304, puis ouvrez `TP6/pom.xml` dans IntelliJ IDEA comme aux TP précédents. Vous devez voir les deux exercices `templatemethod` et `state`. Le projet doit se compiler sans erreur. Validez (commit) votre travail sur votre dépôt personnel à la fin de chaque exercice.

## Exercice 1 : calcul du TTC de commandes, le pattern Template Method (1 h 15)

Le code de cet exercice est dans le dossier `templatemethod`.

Nous développons une application pour le calcul du montant TTC de deux types de commandes : françaises et internationales. Dans les deux cas, le TTC s’obtient en additionnant le montant HT, la TVA et les frais de livraison. Cette formule va évoluer à brève échéance.

Le taux de TVA des commandes françaises est actuellement de 20 %, et celui des commandes à l’international est de 10 %. Par ailleurs, les frais de livraison sont fixés pour chaque commande française, alors que ceux des commandes à l’international sont définis par pays.

On précise que de nouveaux types de commandes devraient être définis à court terme, et que la formule de calcul du TTC évolue régulièrement, mais reste globalement la même pour tout type de commande.

**Action 1.** **Définissez** une contrainte de couplage correspondant aux hypothèses de l’énoncé.

**Action 2.** **Écrivez** des tests unitaires pour vérifier la correction du code fourni. Placez-les dans le dossier de tests de `templatemethod`, dans le paquetage `commerce`.

**Action 3.** **Faites** respecter cette contrainte à l’aide du design pattern Template Method.

**Action 4.** **Vérifiez** que le code continue de réussir les tests.

## Exercice 2 : gestion de commandes, le pattern State (1 h 45)

Le code de cet exercice est dans le dossier `state`.

On gère les commandes des clients, de l’enregistrement à la livraison. Une commande n’est pas systématiquement payée à son enregistrement. Cependant, elle ne peut être livrée qu’après paiement. Les commandes ne sont plus remboursables après livraison.

Ces règles de gestion vont évoluer à brève échéance. Par exemple, la livraison pourrait devenir possible même sans paiement, et le remboursement pourrait être autorisé après la livraison.

**Action 5.** **Définissez** une contrainte de couplage correspondant aux hypothèses de l’énoncé.

**Action 6.** **Écrivez** des tests unitaires pour vérifier la correction du code fourni. Placez-les dans le dossier de tests de `state`, dans le paquetage `commande`.

**Action 7.** **Faites** respecter cette contrainte à l’aide du design pattern State.

**Action 8.** **Vérifiez** la non-régression : les tests doivent toujours réussir.
