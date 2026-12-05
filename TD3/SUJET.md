# TD3 — Tester la classe qui choisit le coup

R304, formation initiale — une séance — groupes de 3 à 5, les mêmes qu’aux TD précédents. N’utilisez pas d’IA pendant le TD.

**Comment lire ce sujet.** Le sujet donne des listes numérotées d’**Actions** ; le verbe de chaque action est en gras. « **Sur la feuille :** » indique ce que vous devez écrire sur la feuille de groupe. « **Résultat attendu :** » indique ce que vous devez voir. La dernière partie est facultative.

## Démarrage (10 min)

Le dossier `TD3` contient une nouvelle version du moteur d’échecs. Vous travaillez dans ce dossier, et non dans celui d’un TD précédent.

**Actions**

1. **Récupérez** le dossier `TD3` dans votre dépôt local, comme pour les TD précédents. **Ouvrez** ensuite `TD3/pom.xml` : **File > Open**, puis **Open as Project** et **This Window**.
2. **Lancez** tous les tests : faites un clic droit sur le dossier `src/test/java`, puis choisissez **Run 'All Tests'**. **Résultat attendu :** les 36 tests réussissent.

## Les tests de la classe qui choisit le coup (60 min)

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
5. **Lancez** vos deux tests. **Résultat attendu :** ils réussissent. Le projet compte alors 38 tests.

**Sur la feuille :** dans votre second test, pour quel camp la position est-elle perdue ? Pourquoi est-ce une bonne nouvelle pour les blancs ? Pourquoi `ChooseBestMoveService` préfère-t-elle h6-d6 aux autres coups ?

## Bilan (5 min)

**Sur la feuille**, écrivez une ligne pour chacun de ces deux points :

1. ce qu’un évaluateur factice permet de tester ;
2. ce qui, dans le constructeur de `ChooseBestMoveService`, permet à un test de lui passer un évaluateur factice.

Au TD4, vous chercherez un défaut dans le code de ce moteur.

## Pour les groupes rapides (facultatif)

**Écrivez** un troisième test de `ChooseBestMoveService`. Utilisez `EvaluateurFactice` et cette position : roi blanc en b6, tour en h8, roi noir en a8, et c’est aux noirs de jouer. Le roi noir est mat. `chooseMove` doit alors renvoyer un `Optional` vide, ce que `isEmpty()` permet de vérifier.
