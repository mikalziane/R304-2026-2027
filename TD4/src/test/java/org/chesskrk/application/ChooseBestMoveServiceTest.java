package org.chesskrk.application;

import org.chesskrk.application.port.out.EndgameOracle;
import org.chesskrk.application.port.out.Evaluation;
import org.chesskrk.application.usecase.ChooseBestMoveService;
import org.chesskrk.domain.Color;
import org.chesskrk.domain.GameStatus;
import org.chesskrk.domain.Move;
import org.chesskrk.domain.Position;
import org.chesskrk.domain.Rules;
import org.chesskrk.domain.Square;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ChooseBestMoveServiceTest {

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
            // La position reçue est celle d'après le coup des blancs : elle est perdue pour les noirs.
            if (position.rook().equals(Square.parse("d6"))) {
                return Evaluation.loss(2);
            }
            return Evaluation.loss(6);
        }
    }

    @Test
    void entreDeuxMatsChoisitLePlusRapide() {
        ChooseBestMoveService service = new ChooseBestMoveService(new EvaluateurDeuxMats());
        Position position = Position.of(Square.parse("b6"), Square.parse("h6"), Square.parse("c8"), Color.WHITE);
        Move coupAttendu = new Move(Square.parse("h6"), Square.parse("d6"));
        assertEquals(Optional.of(coupAttendu), service.chooseMove(position));
    }

    // Partie facultative : sans coup légal, aucun coup n'est choisi.
    @Test
    void sansCoupLegalNeChoisitAucunCoup() {
        ChooseBestMoveService service = new ChooseBestMoveService(new EvaluateurFactice());
        Position mat = Position.of(Square.parse("b6"), Square.parse("h8"), Square.parse("a8"), Color.BLACK);
        assertTrue(service.chooseMove(mat).isEmpty());
    }
}
