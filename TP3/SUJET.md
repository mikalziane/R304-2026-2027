# R304 TP3 Cacher les cas particuliers et ce qui change

Mikal Ziane — BUT Informatique — 2026–2027

Durée : 3 heures. Thèmes : méta-principe « cacher les cas particuliers et ce qui change », principes SOLID.

## Démarrage

Mettez à jour votre clone du dépôt R304, puis ouvrez `TP3/pom.xml` dans IntelliJ IDEA comme aux TP précédents. Vous devez voir les deux exercices `rectangle` et `entreprise`. Lancez `EmployeTest` et `EntrepriseTest` : les deux tests doivent réussir. Validez (commit) votre travail sur votre dépôt personnel à la fin de chaque exercice.

## Exercice 1 : le rectangle

Une classe `Rectangle` simplifiée représente des rectangles ayant des dimensions entières. Pour le moment, l’affichage du rectangle se fait sur la console avec des lignes d’étoiles en fonction des dimensions du rectangle. D’autres sortes d’interfaces utilisateur seront bientôt implantées.

**Action 1.** Quels principes SOLID sont violés par la classe `Rectangle` ?

> Cette question est pour discussion : il n’y aura pas de question de ce type au DST, car la réponse peut entraîner des débats. Par contre, retenez le « méta-principe ».

**Action 2.** **Exprimez** en français une contrainte de couplage visant à limiter l’impact des changements annoncés.

**Action 3.** **Ajoutez** des tests unitaires à la classe `Rectangle` et **corrigez** les problèmes détectés. Placez vos tests dans `rectangle/src/test/java/rectangle`.

## Exercice 2 : l’entreprise et ses employés

Le programme qui vous est fourni comprend deux classes, `Entreprise` et `Employe`. La masse salariale de l’entreprise est la somme des payes de tous les employés. La paye ne doit pas être confondue avec le salaire, qui ne comprend pas les suppléments éventuels. Actuellement, les secrétaires sont les seuls postes pour lesquels les heures supplémentaires sont payées. D’autres types de postes seront embauchés à brève échéance, avec des règles de calcul de paye spécifiques à chacun.

**Action 4.** Quels principes SOLID sont violés par ce programme ?

**Action 5.** **Exprimez** en français une contrainte de couplage visant à prévenir ce problème.

**Action 6.** **Corrigez** les problèmes détectés. Les tests doivent continuer de réussir.

## Si le temps le permet

Finissez les exercices des précédents TP qui n’avaient pas pu être finis. Dans le TP1 notamment, assurez-vous que la classe `Refuge` ne crée pas elle-même les instances d’animaux, qu’un dictionnaire contient les capacités des différentes espèces et qu’aucune entrée-sortie n’a lieu en dehors du paquetage `ihm`. Vous pouvez aussi factoriser le code commun aux animaux dans une classe abstraite `Animal`.

Vous pouvez aussi faire les diagrammes d’architecture des exercices des précédents TP en utilisant PlantUML. Vérifiez qu’avant correction l’architecture ne respecte pas les principes SRP ou DIP, et qu’après correction ces principes sont respectés.
