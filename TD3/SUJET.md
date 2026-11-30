# TD3 — Une règle du jeu mal placée

R304, formation initiale — 90 minutes — groupes de 3 à 5, les mêmes qu’aux TD précédents. N’utilisez pas d’IA pendant le TD.

**Comment lire ce sujet.** Chaque partie donne une liste numérotée d’**Actions** ; le verbe de chaque action est en gras. « **Sur la feuille :** » indique ce que vous devez écrire sur la feuille de groupe. « **Résultat attendu :** » indique ce que vous devez voir. La dernière partie est facultative.

## Démarrage (10 min)

Le dossier `TD3` contient une nouvelle version du moteur d’échecs. Vous travaillez dans ce dossier, et non dans celui d’un TD précédent.

**Actions**

1. **Récupérez** le dossier `TD3` dans votre dépôt local, comme pour les TD précédents. **Ouvrez** ensuite `TD3/pom.xml` : **File > Open**, puis **Open as Project** et **This Window**.
2. **Lancez** tous les tests : faites un clic droit sur le dossier `src/test/java`, puis choisissez **Run 'All Tests'**. **Résultat attendu :** les 36 tests réussissent.

## Partie 1 — Tester la classe qui choisit le coup (25 min)

La classe qui choisit le coup, `ChooseBestMoveService`, reçoit l’évaluateur par son constructeur. Un test peut donc lui passer un **évaluateur factice** (en anglais, *fake*). Un évaluateur factice est une petite classe écrite dans le fichier de test. Elle implémente l’interface `EndgameOracle` et renvoie les évaluations que l’auteur du test a choisies. Le test vérifie ainsi `ChooseBestMoveService` seule, sans `NaiveOracle` ni `RetrogradeTablebase`. Vous retrouverez les objets factices en R402.

**Actions**

1. **Créez** le package `org.chesskrk.application` sous `src/test/java` (clic droit, puis **New > Package**). **Créez**-y la classe de test `ChooseBestMoveServiceTest`. **Recopiez** le code ci-dessous à l’intérieur de cette classe, entre ses accolades. Avec `Alt+Entrée`, **importez** chaque nom affiché en rouge. Pour `Test`, `assertEquals` et `fail`, choisissez `org.junit.jupiter.api`. Pour `Optional`, choisissez `java.util.Optional`. Pour tous les autres noms, choisissez le package `org.chesskrk`, et non `java.awt` ni `javax.swing`.

   ```java
   static final class EvaluateurFactice implements EndgameOracle {
       @Override
       public Evaluation evaluate(Position position) {
           if (Rules.status(position) == GameStatus.CHECKMATE) {
               return Evaluation.loss(0);
           }
           return Evaluation.DRAW;
       }
   }

   @Test
   void choisitLeMatEnUnCoup() {
       ChooseBestMoveService service = new ChooseBestMoveService(new EvaluateurFactice());
       Position position = Position.of(Square.parse("b6"), Square.parse("h7"), Square.parse("a8"), Color.WHITE);
       Move coupAttendu = new Move(Square.parse("h7"), Square.parse("h8"));
       assertEquals(Optional.of(coupAttendu), service.chooseMove(position));
   }

   static final class EvaluateurDeuxMats implements EndgameOracle {
       @Override
       public Evaluation evaluate(Position position) {
           // À compléter à l'action 4.
           return Evaluation.DRAW;
       }
   }

   @Test
   void entreDeuxMatsChoisitLePlusRapide() {
       fail("Test à écrire à l'action 4");
   }
   ```

2. **Lisez** le premier évaluateur et le test. `EvaluateurFactice` distingue deux cas : une position de mat est perdue pour le camp qui doit jouer ; toute autre position est nulle. Dans le code, le camp qui doit jouer s’appelle le camp au trait. Le test part de cette position : roi blanc en b6, tour en h7, roi noir en a8, et c’est aux blancs de jouer. Il vérifie que `ChooseBestMoveService` choisit le coup h7-h8, qui mate le roi noir.
3. **Lancez** le test `choisitLeMatEnUnCoup` : cliquez sur la flèche verte située à gauche de son nom. **Résultat attendu :** il réussit. Le second test, `entreDeuxMatsChoisitLePlusRapide`, échouerait : il n’est pas encore écrit.
4. **Complétez** le second test, `entreDeuxMatsChoisitLePlusRapide`. Il vérifie que, lorsque plusieurs coups mènent au mat, `ChooseBestMoveService` choisit celui qui mate le plus vite.

   La situation du test :

   - **Position de départ :** roi blanc en b6, tour en h6, roi noir en c8, et c’est aux blancs de jouer.
   - **Coup attendu :** h6-d6 : la tour va de h6 en d6. Après ce coup, le roi noir n’a qu’un coup légal, c8-b8, puis la tour le mate en d8. Après h6-d6, le mat arrive donc en 2 demi-coups : un coup des noirs, puis un coup des blancs. Un demi-coup est le coup d’un seul camp. Tous les autres coups des blancs mènent au mat plus lentement.

   Ce que vous devez écrire :

   - Dans la classe `EvaluateurDeuxMats`, **remplacez** le contenu de la méthode `evaluate`, y compris la ligne `return Evaluation.DRAW;`. Cette méthode reçoit la position obtenue après le coup des blancs. Elle doit renvoyer « position perdue en 2 demi-coups » si la tour est en d6, et « position perdue en 6 demi-coups » sinon.
   - Dans le test, **remplacez** la ligne `fail(...)` par quatre lignes, sur le modèle du premier test. La première crée le service avec `new EvaluateurDeuxMats()`. La deuxième crée la position de départ. La troisième crée le coup attendu : `new Move(Square.parse("h6"), Square.parse("d6"))`. La quatrième vérifie, avec `assertEquals`, que `service.chooseMove(position)` renvoie `Optional.of(coupAttendu)`, comme dans le premier test.

   Voici trois indications. `position.rook()` renvoie la case de la tour. Deux cases se comparent avec `equals`, et non avec `==`. `Evaluation.loss(n)` crée l’évaluation « position perdue en `n` demi-coups ».
5. **Lancez** vos deux tests. **Résultat attendu :** ils réussissent.

**Sur la feuille :** dans votre second test, pour quel camp la position est-elle perdue ? Pourquoi est-ce une bonne nouvelle pour les blancs ? Pourquoi `ChooseBestMoveService` préfère-t-elle h6-d6 aux autres coups ?

## Partie 2 — Trouver et corriger le défaut (50 min)

### Étape 1 — Le défaut (10 min)

**Actions**

1. **Lancez** `src/main/java/org/chesskrk/infrastructure/Main.java`. **Résultat attendu :** le moteur joue sa tour de a1 en a5. Votre roi, en e5, est en échec : la tour attaque toute la cinquième rangée.
2. **Tapez** `d5`. **Résultat attendu :** le programme accepte ce coup et affiche votre roi en d5. Pourtant, votre roi est resté sur la cinquième rangée : il est toujours en échec, et ce coup est illégal. **Tapez** ensuite `q` pour quitter.
3. **Recopiez** le test ci-dessous dans la classe `ConsoleGameTest`, qui se trouve dans `src/test/java/org/chesskrk/adapter/console`. Ce test rejoue la même situation avec un moteur factice.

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

### Étape 2 — Le diagnostic (15 min)

Aux échecs, le mot anglais *file* désigne une colonne, et *rank* une rangée.

**Actions**

1. **Ouvrez** `adapter/console/ConsoleGame.java` et **lisez** la méthode `blackKingMayGoTo`. **Sur la feuille :** écrivez les trois conditions qu’elle vérifie, puis le cas qu’elle oublie.
2. **Ouvrez** `domain/Rules.java`. **Lisez** la méthode `isLegalMove`, puis les méthodes `blackMoves` et `isAttackedByWhite`, qu’elle utilise. **Sur la feuille :** la règle « un roi ne va pas sur une case attaquée » est écrite à deux endroits du programme. Quels sont ces deux endroits ? Dans quelle couche chacun se trouve-t-il ?
3. **Répondez** : dans quelle couche une règle du jeu d’échecs doit-elle être écrite ? Pourquoi ?
4. **Répondez** : au démarrage, tous les tests réussissaient, y compris les tests d’architecture de `CleanArchitectureTest`. Pourquoi ces tests ne détectent-ils pas ce défaut ? Aidez-vous de la règle des couches.

**Faites le point avec l’enseignant** avant de continuer.

### Étape 3 — Le principe de la solution (5 min)

Une règle du jeu ne doit être écrite qu’une fois, dans le domaine. Les autres couches ne la réécrivent pas : elles appellent le domaine. Quand une règle est écrite deux fois, les deux versions finissent par se contredire, comme ici.

**Sur la feuille :** que doit faire `ConsoleGame` au lieu de vérifier elle-même le coup du roi noir ?

### Étape 4 — Le refactoring (10 min)

**Actions**

1. **Remplacez**, dans la méthode `blackMoves` de `ConsoleGame`, l’appel `blackKingMayGoTo(to)` par `Rules.isLegalMove(position, move)`. La ligne devient `if (!Rules.isLegalMove(position, move)) {`.
2. **Supprimez** la méthode `blackKingMayGoTo`, devenue inutile.
3. **Relancez** tous les tests. **Résultat attendu :** les 39 tests réussissent, y compris `refuseQueLeRoiNoirResteEnEchec`.
4. **Relancez** `Main` et **tapez** `d5`. **Résultat attendu :** le programme refuse ce coup.
5. **Validez** vos modifications (commit) avec le message « TD3 : la console appelle les règles du domaine ». **Poussez**-les ensuite vers la branche `main` de votre dépôt privé (**Git > Push**).

### Étape 5 — La vérification (10 min)

**Actions**

1. **Écrivez** un test dans la classe `RulesTest`, qui se trouve dans `src/test/java/org/chesskrk/domain`. Ce test vérifie la règle dans le domaine, sans console.
   - Position : roi blanc en e1, tour en a5, roi noir en e5, et c’est aux noirs de jouer. Dans `RulesTest`, elle s’écrit `pos("e1", "a5", "e5", Color.BLACK)`.
   - Le coup e5-d5 doit être illégal. Le coup e5-d4 doit être légal.
   - `Rules.isLegalMove(position, coup)` indique si un coup est légal. Un coup s’écrit `new Move(Square.parse("e5"), Square.parse("d5"))`.
2. **Lancez** tous les tests. **Résultat attendu :** les 40 tests réussissent.
3. **Validez** (commit) et **poussez** (push), comme à l’étape 4.

## Bilan (5 min)

**Sur la feuille**, écrivez une ligne pour chacun de ces trois points :

1. ce qu’un évaluateur factice permet de tester ;
2. le défaut du programme : quelle règle était écrite deux fois, et dans quelles couches ;
3. pourquoi les tests d’architecture ne suffisent pas à trouver tous les défauts.

## Pour les groupes rapides (facultatif)

**Écrivez** un troisième test de `ChooseBestMoveService`. Utilisez `EvaluateurFactice` et cette position : roi blanc en b6, tour en h8, roi noir en a8, et c’est aux noirs de jouer. Le roi noir est mat. `chooseMove` doit alors renvoyer un `Optional` vide, ce que `isEmpty()` permet de vérifier.
