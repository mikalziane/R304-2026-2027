# TD4 — Une règle du jeu mal placée

R304, formation initiale — 90 minutes — groupes de 3 à 5, les mêmes qu’aux TD précédents. N’utilisez pas d’IA pendant le TD.

**Comment lire ce sujet.** Chaque étape donne une liste numérotée d’**Actions** ; le verbe de chaque action est en gras. « **Sur la feuille :** » indique ce que vous devez écrire sur la feuille de groupe. « **Résultat attendu :** » indique ce que vous devez voir. La dernière partie est facultative.

Le programme fourni contient un défaut, et pourtant tous ses tests réussissent. Vous allez le trouver, le corriger, puis vérifier la règle par un test. Le TD suit les cinq étapes habituelles : le défaut, le diagnostic, le principe de la solution, le refactoring et la vérification.

## Démarrage (10 min)

Le dossier `TD4` contient le moteur d’échecs, avec les trois tests de `ChooseBestMoveService` du TD3 : les deux tests de la séance et le test facultatif. Vous travaillez dans ce dossier, et non dans celui d’un TD précédent.

**Actions**

1. **Récupérez** le dossier `TD4` dans votre dépôt local, comme pour les TD précédents. **Ouvrez** ensuite `TD4/pom.xml` : **File > Open**, puis **Open as Project** et **This Window**.
2. **Lancez** tous les tests : faites un clic droit sur le dossier `src/test/java`, puis choisissez **Run 'All Tests'**. **Résultat attendu :** les 39 tests réussissent.

## Étape 1 — Le défaut (10 min)

**Actions**

1. **Lancez** `src/main/java/org/chesskrk/infrastructure/Main.java`. **Résultat attendu :** le moteur joue sa tour de a1 en a5. Votre roi, en e5, est en échec : la tour attaque toute la cinquième rangée.
2. **Tapez** `d5`. **Résultat attendu :** le programme accepte ce coup et affiche votre roi en d5. Pourtant, votre roi est resté sur la cinquième rangée : il est toujours en échec, et ce coup est illégal. **Tapez** ensuite `q` pour quitter.
3. **Recopiez** le test ci-dessous dans la classe `ConsoleGameTest`, qui se trouve dans `src/test/java/org/chesskrk/adapter/console`. Ce test rejoue la même situation avec un moteur factice : un objet écrit dans le test, qui joue des coups fixés à l’avance, comme l’évaluateur factice du TD3 renvoyait des évaluations fixées à l’avance.

   ```java
   @Test
   void refuseQueLeRoiNoirResteEnEchec() {
       Deque<String> saisies = new ArrayDeque<>(List.of("d5", "q"));
       List<String> sorties = new ArrayList<>();
       // Un moteur factice : sa tour va de a1 en a5 et donne échec, puis elle revient en a1.
       ChooseMoveUseCase moteurFactice = p -> Optional.of(
               new Move(p.rook(), Square.parse(p.rook().equals(Square.parse("a1")) ? "a5" : "a1")));
       ConsoleGame partie = new ConsoleGame(moteurFactice, depart(), saisies::poll, sorties::add);

       partie.play();

       assertTrue(sorties.stream().anyMatch(l -> l.startsWith("Coup illégal")));
   }
   ```

4. **Lancez** ce test. **Résultat attendu :** il échoue. C’est normal : il décrit ce que le programme devrait faire.

## Étape 2 — Le diagnostic (15 min)

Aux échecs, le mot anglais *file* désigne une colonne, et *rank* une rangée.

**Actions**

1. **Ouvrez** `adapter/console/ConsoleGame.java` et **lisez** la méthode `blackKingMayGoTo`. **Sur la feuille :** écrivez les trois conditions qu’elle vérifie, puis le cas qu’elle oublie.
2. **Ouvrez** `domain/Rules.java`. **Lisez** la méthode `isLegalMove`, puis les méthodes `blackMoves` et `isAttackedByWhite`, qu’elle utilise. **Sur la feuille :** la règle « un roi ne va pas sur une case attaquée » est écrite à deux endroits du programme. Quels sont ces deux endroits ? Dans quelle couche chacun se trouve-t-il ?
3. **Répondez** : dans quelle couche une règle du jeu d’échecs doit-elle être écrite ? Pourquoi ?
4. **Répondez** : au démarrage, tous les tests réussissaient, y compris les tests d’architecture de `CleanArchitectureTest`. Pourquoi ces tests ne détectent-ils pas ce défaut ? Aidez-vous de la règle des couches.

**Faites le point avec l’enseignant** avant de continuer.

## Étape 3 — Le principe de la solution (5 min)

Une règle du jeu ne doit être écrite qu’une fois, dans le domaine. Les autres couches ne la réécrivent pas : elles appellent le domaine. Quand une règle est écrite deux fois, les deux versions finissent par se contredire, comme ici.

**Sur la feuille :** que doit faire `ConsoleGame` au lieu de vérifier elle-même le coup du roi noir ?

## Étape 4 — Le refactoring (10 min)

**Actions**

1. **Remplacez**, dans la méthode `blackMoves` de `ConsoleGame`, l’appel `blackKingMayGoTo(to)` par `Rules.isLegalMove(position, move)`. La ligne devient `if (!Rules.isLegalMove(position, move)) {`.
2. **Supprimez** la méthode `blackKingMayGoTo`, devenue inutile.
3. **Relancez** tous les tests. **Résultat attendu :** les 40 tests réussissent, y compris `refuseQueLeRoiNoirResteEnEchec`.
4. **Relancez** `Main` et **tapez** `d5`. **Résultat attendu :** le programme refuse ce coup.
5. **Validez** vos modifications (commit) avec le message « TD4 : la console appelle les règles du domaine ». **Poussez**-les ensuite vers la branche `main` de votre dépôt privé (**Git > Push**).

## Étape 5 — La vérification (10 min)

**Actions**

1. **Écrivez** un test dans la classe `RulesTest`, qui se trouve dans `src/test/java/org/chesskrk/domain`. Ce test vérifie la règle dans le domaine, sans console.
   - Position : roi blanc en e1, tour en a5, roi noir en e5, et c’est aux noirs de jouer. Dans `RulesTest`, elle s’écrit `pos("e1", "a5", "e5", Color.BLACK)`.
   - Le coup e5-d5 doit être illégal. Le coup e5-d4 doit être légal.
   - `Rules.isLegalMove(position, coup)` indique si un coup est légal. Un coup s’écrit `new Move(Square.parse("e5"), Square.parse("d5"))`.
2. **Lancez** tous les tests. **Résultat attendu :** les 41 tests réussissent.
3. **Validez** (commit) et **poussez** (push), comme à l’étape 4.

## Bilan (5 min)

**Sur la feuille**, écrivez une ligne pour chacun de ces deux points :

1. le défaut du programme : quelle règle était écrite deux fois, et dans quelles couches ;
2. pourquoi les tests d’architecture ne suffisent pas à trouver tous les défauts.

## Pour les groupes rapides (facultatif)

Ces trois exercices sont indépendants. Faites-les dans l’ordre que vous voulez.

### Facultatif 1 — Un coup légal que l’ancien code refusait

La méthode `blackKingMayGoTo`, que vous avez supprimée, avait un second défaut : elle interdisait au roi noir toutes les cases de la colonne de la tour, même quand le roi blanc se trouvait entre la tour et la case d’arrivée. Dans ce cas, la tour n’attaque pas cette case, et le coup est légal.

**Écrivez** un test dans `ConsoleGameTest`, sur le modèle de `refuseQueLeRoiNoirResteEnEchec`. Ce test vérifie que la console accepte un tel coup. Dans la position choisie, le roi blanc, en a3, se trouve entre la tour, en a1, et la case a5 : la tour n’attaque donc pas a5.

- **Position de départ :** roi blanc en a3, tour en h1, roi noir en b6, et c’est aux blancs de jouer. Elle s’écrit `Position.of(Square.parse("a3"), Square.parse("h1"), Square.parse("b6"), Color.WHITE)`. Passez-la au constructeur de `ConsoleGame`, à la place de `depart()`.
- **Moteur factice :** reprenez la lambda du test `refuseQueLeRoiNoirResteEnEchec`, et changez-y les cases : si la tour est en h1, elle va en a1 ; sinon, elle va en h1.
- **Saisies :** `a5`, puis `q`.
- **Ce que le test vérifie :** aucune ligne affichée ne commence par « Coup illégal », ce qui s’écrit avec `noneMatch` à la place de `anyMatch` ; et le roi noir est en a5, ce qui s’écrit `assertEquals(Square.parse("a5"), partie.position().blackKing())`.

**Lancez** ce test. **Résultat attendu :** il réussit. Avec le code fourni au début du TD, il aurait échoué.

### Facultatif 2 — Un moteur factice écrit comme une classe

Dans le test `refuseQueLeRoiNoirResteEnEchec`, le moteur factice est écrit en une seule expression, appelée lambda. On peut aussi l’écrire comme une classe, comme l’évaluateur factice du TD3.

**Actions**

1. **Écrivez**, à l’intérieur de la classe `ConsoleGameTest`, une classe `static final class MoteurFactice` qui implémente l’interface `ChooseMoveUseCase`. Cette interface n’a qu’une méthode : `Optional<Move> chooseMove(Position position)`. Dans votre classe, cette méthode renvoie le coup de la tour vers a5 si la tour est en a1, et le coup de la tour vers a1 sinon. Un coup de la tour vers a5 s’écrit `new Move(position.rook(), Square.parse("a5"))`, et se place dans `Optional.of(...)`.
2. **Remplacez**, dans le test, la lambda par `new MoteurFactice()` : la lambda est tout ce qui suit le signe `=`, sur deux lignes, jusqu’au point-virgule.
3. **Relancez** le test. **Résultat attendu :** il réussit toujours.

**Sur la feuille :** quelle interface le moteur factice implémente-t-il ? Quelle interface l’évaluateur factice du TD3 implémentait-il ? Dans chacun des deux cas, quelle classe le test vérifie-t-il ?

### Facultatif 3 — Écrire un test d’architecture

Les tests d’architecture de `CleanArchitectureTest` sont écrits avec une bibliothèque appelée ArchUnit. Chaque règle dit quelles dépendances sont interdites. Vous allez écrire une nouvelle règle, pour cette contrainte : **le domaine ne fait aucune entrée-sortie**. En Java, les classes d’entrée-sortie sont dans le package `java.io`.

**Actions**

1. **Ouvrez** `src/test/java/org/chesskrk/architecture/CleanArchitectureTest.java` et **lisez** la règle `domainIsPure`. **Sur la feuille :** traduisez cette règle en français.
2. **Créez**, dans le même package, la classe de test `DomaineSansEntreeSortieTest`. **Recopiez**-y le code ci-dessous, puis **importez** chaque nom affiché en rouge avec `Alt+Entrée` : choisissez toujours un package qui commence par `com.tngtech.archunit`. Pour `noClasses`, choisissez **Import static method**, puis `ArchRuleDefinition.noClasses`.

   ```java
   @AnalyzeClasses(packages = "org.chesskrk", importOptions = ImportOption.DoNotIncludeTests.class)
   class DomaineSansEntreeSortieTest {

       @ArchTest
       static final ArchRule leDomaineNeFaitAucuneEntreeSortie = noClasses()
               .that().resideInAPackage("À COMPLÉTER")
               .should().dependOnClassesThat().resideInAPackage("À COMPLÉTER");
   }
   ```

3. **Complétez** les deux noms de packages, sur le modèle de `domainIsPure`. Le premier est celui du domaine, tel qu’il est écrit dans `domainIsPure`. Le second est celui des entrées-sorties. Un nom de package terminé par `..`, comme `"java.io.."`, désigne ce package et tous ses sous-packages.
4. **Lancez** ce test. **Résultat attendu :** il réussit.
5. **Ajoutez** la ligne `System.out.println("essai");` au début de la méthode `isLegalMove` de `Rules`, puis **relancez** le test. **Résultat attendu :** il échoue. **Sur la feuille :** recopiez la ligne du message d’erreur qui contient `Rules.isLegalMove` et `java.io.PrintStream`, avec son numéro de ligne.
6. **Supprimez** la ligne ajoutée, puis **relancez** tous les tests. **Résultat attendu :** ils réussissent tous.

**Sur la feuille :** une règle de ce genre aurait-elle pu détecter le défaut que vous avez corrigé à l’étape 4 ? Pourquoi ?
