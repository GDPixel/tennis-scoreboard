package org.example.scoreboard.domain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;


class GameTest {
    private Game game;

    @BeforeEach
    void setUp() {
        game = new Game();
    }

    @Test
    void shouldStartWithZeroPointsAndNoWinner() {
        assertEquals(Point.ZERO, game.getPoints(PlayerSide.FIRST));
        assertEquals(Point.ZERO, game.getPoints(PlayerSide.SECOND));
        assertEquals(Optional.empty(), game.getWinner());
    }

    @Test
    void shouldProgressPointsInRegularGame() {
        game.score(PlayerSide.FIRST);
        assertEquals(Point.FIFTEEN, game.getPoints(PlayerSide.FIRST));
        assertEquals(Point.ZERO, game.getPoints(PlayerSide.SECOND));

        game.score(PlayerSide.FIRST);
        assertEquals(Point.THIRTY, game.getPoints(PlayerSide.FIRST));
        assertEquals(Point.ZERO, game.getPoints(PlayerSide.SECOND));

        game.score(PlayerSide.FIRST);
        assertEquals(Point.FORTY, game.getPoints(PlayerSide.FIRST));
        assertEquals(Point.ZERO, game.getPoints(PlayerSide.SECOND));
    }

    @Test
    void shouldWinGameFromAdvantage() {
        reachDeuce();

        game.score(PlayerSide.FIRST);
        assertEquals(Point.ADVANTAGE, game.getPoints(PlayerSide.FIRST));
        assertEquals(Optional.empty(), game.getWinner());

        game.score(PlayerSide.FIRST);
        assertEquals(Optional.of(PlayerSide.FIRST), game.getWinner(), "Первый игрок должен победить");
    }

    @Test
    void shouldReturnToDeuceWhenOpponentWinsAdvantagePoint() {
        reachDeuce();

        game.score(PlayerSide.FIRST);
        game.score(PlayerSide.SECOND);

        assertEquals(Point.FORTY, game.getPoints(PlayerSide.FIRST));
        assertEquals(Point.FORTY, game.getPoints(PlayerSide.SECOND));
        assertEquals(Optional.empty(), game.getWinner());
    }

    @Test
    void shouldWinGameWithFourStraightPoints() {
        scorePoints(PlayerSide.FIRST, 4);
        assertEquals(Optional.of(PlayerSide.FIRST), game.getWinner(), "Первый игрок должен победить");
    }

    @Test
    void shouldAllowSecondPlayerToWinGame() {
        scorePoints(PlayerSide.SECOND, 4);
        assertEquals(Optional.of(PlayerSide.SECOND), game.getWinner(), "Второй игрок должен победить");
    }

    @Test
    void shouldThrowWhenScoringNullPlayer() {
        assertThrows(NullPointerException.class, () -> game.score(null));
    }

    @Test
    void shouldThrowWhenScoringAfterGameFinished() {
        scorePoints(PlayerSide.FIRST, 4);
        assertThrows(IllegalStateException.class, () -> game.score(PlayerSide.SECOND));
    }

    private void reachDeuce() {
        scorePoints(PlayerSide.FIRST, 3);
        scorePoints(PlayerSide.SECOND, 3);
    }

    private void scorePoints(PlayerSide player, int count) {
        for (int i = 0; i < count; i++) {
            game.score(player);
        }
    }
}
