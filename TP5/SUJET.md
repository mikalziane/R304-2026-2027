# R304 TP5 Patterns Bridge et Décorateur

M. Ouziri et M. Ziane — BUT Informatique — 2026–2027

Durée : 3 heures. Thèmes : pattern Bridge, pattern Décorateur.

## Démarrage

Mettez à jour votre clone du dépôt R304, puis ouvrez `TP5/pom.xml` dans IntelliJ IDEA comme aux TP précédents. Vous devez voir les deux exercices `bridge` et `decorateur`. Le projet doit se compiler sans erreur. Validez (commit) votre travail sur votre dépôt personnel à la fin de chaque exercice.

## Exercice 1 : pattern Bridge

Le code de cet exercice est dans le dossier `bridge`.

Nous nous intéressons au calcul du coût de livraison des commandes reçues par un e-commerçant. À l’heure actuelle, ce coût représente 20 % du montant de la commande. Cette tarification va changer dans un futur proche : elle ne prendra pas forcément en compte le seul montant, mais par exemple le poids de la commande. Il est prévu que la nouvelle tarification puisse s’appliquer à une commande déjà créée si un client prend un abonnement. Ne codez ni les clients ni les abonnements, mais permettez de modifier la tarification d’une commande existante.

**Action 1.** **Définissez** une contrainte de couplage, qui interdit des dépendances, pour tenir compte des changements annoncés.

**Action 2.** **Faites** un diagramme d’architecture qui permette de respecter cette contrainte en appliquant le pattern Bridge.

**Action 3.** **Ajoutez** des tests unitaires pour la classe `Commande`. Placez-les dans le dossier de tests de `bridge`, dans le paquetage `commerce`.

**Action 4.** **Modifiez** le code pour respecter cette architecture et la contrainte de couplage. **Ôtez** les créations d’instances indésirables par injection de dépendance.

**Action 5.** Une nouvelle tarification vient d’être décidée pour les clients qui prennent un abonnement : si le poids est strictement inférieur à 1000 grammes, la livraison est gratuite ; sinon, elle coûte 10 €. **Modifiez** les tests pour prendre ce cas en compte pour une commande déjà créée, pour laquelle le client prend ensuite un abonnement, ce qui lui permet alors de profiter de la nouvelle tarification. Testez pour un poids de moins de 1000 grammes, puis pour un poids de 1000 grammes.

**Action 6.** **Modifiez** le code pour que les nouveaux tests réussissent.

## Exercice 2 : pattern Décorateur

Le code de cet exercice est dans le dossier `decorateur`. On y reprend la classe `Commande` de l’exercice précédent, sans le pattern Bridge.

On veut à présent permettre aux clients d’emballer leurs commandes s’ils le souhaitent. Deux types d’emballages sont prévus : l’emballage ordinaire, qui coûte 2 euros et n’ajoute rien au poids, et l’emballage cadeau, qui coûte 5 euros et ajoute 10 grammes au poids.

**Action 7.** **Appliquez** le pattern Décorateur pour respecter ce cahier des charges. Pensez à bien définir les paquetages, et utilisez obligatoirement une classe abstraite pour factoriser le code commun aux décorateurs.

**Action 8.** **Testez** votre code sur une commande de 100 euros et 1000 grammes. La tarification des frais de livraison ne change pas dans cet exercice. En revanche, le montant total de la commande, qui est une méthode à ajouter, doit prendre en compte le coût de l’emballage, en plus du montant de l’article proprement dit et des frais de livraison. Testez une commande sans emballage, une commande avec un emballage ordinaire, et une commande avec un emballage ordinaire plus un emballage cadeau.

Le test fourni, `CommandeTest`, est en commentaire : il appelle la méthode `getMontantTotal`, qui n’existe pas encore, et il ne compilerait pas. **Décommentez**-le quand vous aurez ajouté cette méthode à la classe `Commande`.

**Action 9.** **Faites** un schéma des objets en mémoire correspondant à la commande du test et à ses décorateurs, en montrant par une flèche orientée quel objet référence quel autre.
