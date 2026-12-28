package org.example.scoreboard.domain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class TennisSetTest {
    private TennisSet tennisSet;

    @BeforeEach
    void setUp() {
        tennisSet = new TennisSet();
    }

    @Test
    void shouldStartWithZeroGamesAndNoWinner() {
        assertEquals(0, tennisSet.getGames(PlayerSide.FIRST));
        assertEquals(0, tennisSet.getGames(PlayerSide.SECOND));
        assertEquals(Optional.empty(), tennisSet.getWinner());
    }

    @Test
    void shouldWinForFirstPlayer() {
        winGame(PlayerSide.FIRST);
        assertEquals(1, tennisSet.getGames(PlayerSide.FIRST));

        winGames(PlayerSide.FIRST, 4);
        winGames(PlayerSide.SECOND, 4);
        assertEquals(Optional.empty(), tennisSet.getWinner());

        winGame(PlayerSide.FIRST);
        assertEquals(Optional.of(PlayerSide.FIRST), tennisSet.getWinner());

        assertEquals(6, tennisSet.getGames(PlayerSide.FIRST));
        assertEquals(4, tennisSet.getGames(PlayerSide.SECOND));
    }

    @Test
    void shouldWinForFirstPlayerWithoutTieBreak() {
        winGames(PlayerSide.FIRST, 5);
        winGames(PlayerSide.SECOND, 5);
        winGame(PlayerSide.FIRST);
        assertEquals(Optional.empty(), tennisSet.getWinner());
        assertNull(tennisSet.getTieBreakPoints(PlayerSide.FIRST));

        winGame(PlayerSide.FIRST);
        assertEquals(Optional.of(PlayerSide.FIRST), tennisSet.getWinner());
    }

    @Test
    void shouldTieBreakStart() {
        reachTieBreak();
        assertEquals(6, tennisSet.getGames(PlayerSide.FIRST));
        assertEquals(6, tennisSet.getGames(PlayerSide.SECOND));

        assertNull(tennisSet.getPoints(PlayerSide.FIRST));
        assertNull(tennisSet.getPoints(PlayerSide.SECOND));

        assertEquals(0, tennisSet.getTieBreakPoints(PlayerSide.FIRST));
        assertEquals(0, tennisSet.getTieBreakPoints(PlayerSide.SECOND));
    }

    @Test
    void shouldWinTieBreakForFirstPlayer() {
        reachTieBreak();
        assertEquals(Optional.empty(), tennisSet.getWinner());

        scorePoints(PlayerSide.FIRST, 7);
        assertEquals(Optional.of(PlayerSide.FIRST), tennisSet.getWinner());

        assertEquals(7, tennisSet.getGames(PlayerSide.FIRST));
        assertEquals(6, tennisSet.getGames(PlayerSide.SECOND));
    }

    @Test
    void shouldWinForSecondPlayer() {
        winGames(PlayerSide.SECOND, 6);
        assertEquals(Optional.of(PlayerSide.SECOND), tennisSet.getWinner());
    }

    @Test
    void shouldThrowWhenScoringAfterSetFinished() {
        winGames(PlayerSide.FIRST, 6);
        assertEquals(Optional.of(PlayerSide.FIRST), tennisSet.getWinner());

        assertThrows(IllegalStateException.class, () -> tennisSet.score(PlayerSide.FIRST));
    }

    @Test
    void shouldThrowWhenPlayerIsNull() {
        assertThrows(NullPointerException.class, () -> tennisSet.score(null));
    }

    private void winGame(PlayerSide player) {
        scorePoints(player, 4);
    }

    private void winGames(PlayerSide player, int count) {
        for (int i = 0; i < count; i++) {
            winGame(player);
        }
    }

    private void scorePoints(PlayerSide player, int count) {
        for (int i = 0; i < count; i++) {
            tennisSet.score(player);
        }
    }

    private void reachTieBreak() {
        for (int i = 0; i < 6; i++) {
            winGame(PlayerSide.FIRST);
            winGame(PlayerSide.SECOND);
        }
    }
}
