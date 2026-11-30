# TD2 — Une dépendance de trop

R304 FI — groupes de 3 à 5, les mêmes qu’au TD1. N’utilisez pas d’IA pendant le TD. Les étapes 1 à 4 occupent une séance. Le bilan se fait à la fin de cette séance, ou au début de la suivante. Les durées sont indicatives.

**Comment lire ce sujet.** Le « Contexte » se lit une fois. Chaque étape donne ensuite une liste numérotée d’**Actions** ; le verbe de chaque action est en gras. « **Sur la feuille :** » indique ce que vous devez écrire sur la feuille de groupe, celle du TD1. « **Résultat attendu :** » indique ce que vous devez voir.

## Contexte, à lire une fois

Le code fourni aujourd’hui est une version du moteur d’échecs que vous connaissez. Ce moteur joue mal : il donne des échecs inutiles. Surtout, son code contient une **dépendance nuisible** : la classe qui choisit le coup, `ChooseBestMoveService`, crée elle-même son évaluateur dans son constructeur, avec `new NaiveOracle()`. Or `ChooseBestMoveService` appartient à la couche application, et `NaiveOracle` à la couche des adaptateurs : la règle des couches n’est pas respectée.

Vous allez d’abord mesurer ce que cette dépendance coûte. Vous la supprimerez ensuite, et vous vérifierez qu’elle a disparu.

Désormais, chaque TD se déroule en cinq étapes : la découverte du code fourni et de son défaut, le diagnostic, le principe de la solution, le refactoring (la modification du code sans changement de comportement) et la vérification. Dans ce TD, deux prolongements facultatifs suivent : ils montrent ce que le refactoring rend possible.

**Rappel.** Une flèche de **dépendance** va de la classe dont le code contient le nom d’un type vers ce type. Ce nom peut être le type d’un champ, d’un paramètre ou du résultat d’une méthode ; il peut aussi suivre `new` ou `implements`. Un **appel** à l’exécution n’est pas une dépendance. Une classe peut appeler une méthode d’un objet sans dépendre de la classe de cet objet : il suffit que le code de la classe appelante ne désigne cet objet que par une interface.

## Étape 1 — Le code fourni et son défaut (20 min)

Sauf indication contraire, les chemins des fichiers Java sont donnés à partir de `TD2/src/main/java/org/chesskrk`.

**Actions**

1. **Récupérez** le dossier `TD2` dans votre dépôt local, comme vous l’avez fait pour le TD1 : **Git > Update Project** (`Ctrl+T`). **Résultat attendu :** le dossier `TD2` apparaît dans le panneau **Project** ; sinon, appelez l’enseignant. **Ouvrez** ensuite `TD2/pom.xml` : **File > Open**, puis **Open as Project** et **This Window**.
2. **Lancez** `infrastructure/Main.java` et **jouez** deux coups. **Résultat attendu :** le moteur répond à chaque coup, et il donne des échecs inutiles.
3. **Ouvrez** `application/usecase/ChooseBestMoveService.java`, puis **lisez** le constructeur et les imports. **Sur la feuille :** la ligne qui crée l’évaluateur ; l’import qui désigne une classe d’une autre couche, et le nom de cette couche.
4. **Ouvrez** `infrastructure/Main.java` et **lisez** la méthode `buildUseCase`. **Sur la feuille :** quelle classe choisit l’évaluateur que le moteur utilise, `Main` ou `ChooseBestMoveService` ?
5. **Lancez** tous les tests : faites un clic droit sur le dossier `src/test/java`, puis choisissez **Run 'All Tests'**. **Résultat attendu :** tous les tests réussissent, sauf deux tests de `CleanArchitectureTest`. **Sur la feuille :** les deux messages d’erreur désignent la même ligne de code : laquelle ? Traduisez en français la règle que donne le message du test `applicationKnowsNoAdapters`.

## Étape 2 — Le diagnostic (30 min)

Le changement demandé est le suivant : le moteur doit évaluer les positions avec `RetrogradeTablebase`, la table de finales, au lieu de `NaiveOracle`.

**Actions**

1. **Dessinez** le graphe de dépendances du code fourni, limité à ces six types : `Main`, `ConsoleGame`, `ChooseBestMoveService`, `EndgameOracle`, `NaiveOracle` et `RetrogradeTablebase`. **Justifiez** chaque flèche par une ligne de code. `ConsoleGame` ne pointe vers aucun des cinq autres types : c’est normal. **Tracez** en rouge la dépendance nuisible. **Sur la feuille :** le graphe, et la ligne de code qui justifie la flèche rouge.
2. **Estimez** l’impact du changement demandé : cherchez dans le graphe les flèches qui pointent vers `NaiveOracle`, la classe à remplacer. **Sur la feuille :** les fichiers à modifier.
3. **Décrivez** le défaut en une phrase : quelle classe dépend d’une classe dont elle ne devrait pas dépendre ? Employez les expressions « responsabilité de choisir un coup » et « responsabilité d’évaluer une position ». **Sur la feuille :** cette phrase.

**Faites le point avec l’enseignant** avant de continuer.

## Étape 3 — Le principe de la solution (15 min)

`ChooseBestMoveService` ne doit dépendre que de l’**interface** `EndgameOracle`, et jamais d’une classe qui implémente cette interface. C’est `Main` qui crée l’évaluateur, puis qui le **passe en paramètre au constructeur** de `ChooseBestMoveService` : c’est l’**injection par le constructeur**. Une classe qui crée un objet avec `new` dépend de la classe de cet objet. Une classe qui reçoit un objet dans un paramètre dont le type est une interface ne dépend que de cette interface.

**Actions**

1. **Dessinez**, à côté du graphe actuel, le graphe à obtenir. Dans ce graphe, `ChooseBestMoveService` ne pointe plus que vers `EndgameOracle`. Quelle classe pointe alors vers `NaiveOracle` ?
2. **Listez** les fichiers qu’il faudra modifier pour obtenir ce graphe, et indiquez pour chacun ce qu’il faudra y changer. **Sur la feuille :** cette liste, avec votre estimation du nombre de lignes à modifier dans chaque fichier.
3. **Vérifiez**, sur le graphe à obtenir, que le changement demandé (remplacer `NaiveOracle` par `RetrogradeTablebase`) ne modifie plus que le fichier `Main.java`.

## Étape 4 — Le refactoring (25 min)

Un refactoring modifie l’organisation du code sans modifier ce que fait le programme : le moteur doit jouer de la même façon avant et après.

**Actions**

1. **Remplacez**, dans `ChooseBestMoveService.java`, le constructeur par celui-ci, qui reçoit l’évaluateur en paramètre :

   ```java
   public ChooseBestMoveService(EndgameOracle oracle) {
       this.oracle = oracle;
   }
   ```

2. **Supprimez** l’import de `NaiveOracle`, devenu inutile. **Résultat attendu :** `ChooseBestMoveService.java` ne contient plus le mot `adapter`.
3. **Corrigez** la méthode `Main.buildUseCase`, qui ne compile plus : c’est maintenant à elle de créer l’évaluateur et de le passer au constructeur de `ChooseBestMoveService`. **Importez** `NaiveOracle` avec `Alt+Entrée`.
4. **Relancez** `Main` et **rejouez** deux coups. **Résultat attendu :** le moteur joue comme avant.
5. **Relancez** tous les tests. **Résultat attendu :** tous les tests réussissent, y compris `CleanArchitectureTest`.
6. **Validez** vos modifications (commit) avec le message « TD2 : injection de l’évaluateur par le constructeur ». **Poussez**-les ensuite (push) avec **Git > Push**, comme en TP : la destination doit être `origin/main`, sur votre dépôt privé, et jamais le dépôt du cours. Votre groupe peut aussi choisir le dépôt de l’un d’entre vous comme dépôt commun. Chacun reste alors libre de pousser ses propres essais sur son dépôt personnel.

**Sur la feuille :** les fichiers modifiés et le nombre de lignes modifiées dans chacun ; comparez-les à votre liste de l’étape 3.

## Étape 5 — La vérification

Vous avez déjà fait une première vérification : à l’étape 4, tous les tests ont réussi, y compris les tests d’architecture de `CleanArchitectureTest`. La dépendance nuisible a donc disparu.

Le refactoring a un autre avantage : `ChooseBestMoveService` reçoit l’évaluateur par son constructeur, et un test peut donc lui passer l’évaluateur que l’auteur du test a choisi. Vous écrirez de tels tests au TD3.

## Bilan (10 min)

**Sur la feuille**, écrivez une ligne pour chacun de ces deux points :

1. le défaut : quelle classe dépendait de quelle autre classe, et pourquoi cette dépendance était nuisible ;
2. la solution, décrite avec les expressions « interface `EndgameOracle` » et « injection par le constructeur ».

**Conservez** la feuille : au TD3, vous testerez la classe qui choisit le coup, puis vous étudierez un autre défaut, dans le code des règles du jeu.

## Si votre groupe est en avance

**Commencez** le TD3 : **récupérez** le dossier `TD3` comme vous avez récupéré le dossier `TD2`, puis **ouvrez** `TD3/SUJET.md`.

Les deux prolongements ci-dessous sont facultatifs : vous pouvez les faire en dehors des séances.

## Prolongement 1, facultatif — Un second changement (25 min)

On demande maintenant un second changement : le moteur doit utiliser `RetrogradeTablebase` quand le programme est lancé avec l’argument `table`, et `NaiveOracle` dans tous les autres cas.

**Actions**

1. **Estimez** l’impact de ce changement avant d’écrire du code. **Sur la feuille :** les fichiers à modifier ; dites si `ChooseBestMoveService` en fait partie, et pourquoi.
2. **Modifiez** `Main`. Ajoutez à la méthode `buildUseCase` un paramètre `String[] args`. Cette méthode doit créer l’évaluateur avec `RetrogradeTablebase.build()` si `args` contient au moins un élément et si le premier élément est égal à `"table"`. Sinon, elle doit le créer avec `new NaiveOracle()`. Dans la méthode `main`, remplacez ensuite `buildUseCase()` par `buildUseCase(args)`, et `Main::buildUseCase` par `() -> buildUseCase(args)`.
3. **Lancez** le programme avec l’argument `table` : ouvrez **Run > Edit Configurations…**, écrivez `table` dans le champ **Program arguments**, puis lancez `Main`. **Résultat attendu :** le moteur vous mate en quatorze coups au plus.
4. **Effacez** le contenu du champ **Program arguments**, puis **relancez** le programme. **Résultat attendu :** le moteur donne de nouveau des échecs inutiles.
5. **Relancez** tous les tests, puis **validez** (commit) et **poussez** (push).

**Sur la feuille :** les fichiers modifiés, comparés à votre estimation. Dans le code fourni au début du TD, quelle classe aurait-il fallu modifier pour lire l’argument et créer les deux évaluateurs ?

## Prolongement 2, facultatif — L’évaluateur de votre groupe (35 min)

Vous allez écrire votre propre évaluateur. Voici une idée de départ : moins le roi noir a de coups légaux, plus il est près d’être mat.

**Actions**

1. **Créez** la classe `GroupOracle` dans le package `org.chesskrk.adapter.naive`, à côté de `NaiveOracle`. Les tests d’architecture tiennent déjà compte de ce package : vous n’avez pas à les modifier. **Recopiez**-y ce code, qui réalise l’idée de départ :

   ```java
   public final class GroupOracle implements EndgameOracle {
       @Override
       public Evaluation evaluate(Position position) {
           GameStatus status = Rules.status(position);
           if (status == GameStatus.CHECKMATE) {
               return Evaluation.loss(0);       // le roi noir est mat
           }
           if (status != GameStatus.ONGOING) {
               return Evaluation.DRAW;          // la partie est nulle : pat, ou tour prise
           }
           if (Rules.isAttackedByBlack(position, position.rook())
                   && !position.whiteKing().isAdjacentTo(position.rook())) {
               return Evaluation.win(50);       // la tour peut être prise
           }
           int coupsDuRoiNoir = Rules.legalMoves(position).size();
           return Evaluation.loss(10 + coupsDuRoiNoir);   // l'idée de départ
       }
   }
   ```

2. **Ajoutez** à `Main` un troisième cas : avec l’argument `groupe`, le moteur utilise votre évaluateur.
3. **Jouez** contre votre moteur. **Résultat attendu :** le moteur réduit peu à peu le nombre de cases où votre roi peut aller ; il ne réussit pas toujours à mater.
4. **Améliorez** la dernière ligne de la méthode `evaluate`. Par exemple, tenez compte de la distance entre les deux rois : `position.whiteKing().distanceTo(position.blackKing())`. **Défi :** obtenez que votre moteur vous mate plus souvent.
5. **Relancez** tous les tests, puis **validez** (commit) et **poussez** (push).

**Sur la feuille :** les fichiers créés et les fichiers modifiés pour ajouter votre évaluateur ; dites si `ChooseBestMoveService` a été modifié.
