package org.example.scoreboard.domain;


import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class TieBreakTest {
    private TieBreak tiebreak;

    @BeforeEach
    void setUp() {
        tiebreak = new TieBreak();
    }

    @Test
    void shouldStartWithZeroPointsAndNoWinner() {
        assertEquals(0, tiebreak.getTieBreakPoints(PlayerSide.FIRST));
        assertEquals(0, tiebreak.getTieBreakPoints(PlayerSide.SECOND));
        assertEquals(Optional.empty(), tiebreak.getWinner());
    }

    @Test
    void shouldWinForFirstPlayer() {
        scorePoints(PlayerSide.FIRST, 7);
        assertEquals(Optional.of(PlayerSide.FIRST), tiebreak.getWinner());
    }

    @Test
    void shouldWinForFirstPlayerFromSixAll() {
        reachSixAll();
        assertEquals(Optional.empty(), tiebreak.getWinner());

        scorePoints(PlayerSide.FIRST, 1);
        assertEquals(Optional.empty(), tiebreak.getWinner());

        scorePoints(PlayerSide.FIRST, 1);
        assertEquals(Optional.of(PlayerSide.FIRST), tiebreak.getWinner());
    }

    @Test
    void shouldWinForSecondPlayer() {
        scorePoints(PlayerSide.FIRST, 5);
        scorePoints(PlayerSide.SECOND, 7);
        assertEquals(Optional.of(PlayerSide.SECOND), tiebreak.getWinner());
    }

    @Test
    void shouldThrowWhenScoringAfterTieBreakFinished() {
        scorePoints(PlayerSide.FIRST, 7);
        assertEquals(Optional.of(PlayerSide.FIRST), tiebreak.getWinner());

        assertThrows(IllegalStateException.class, () -> tiebreak.score(PlayerSide.FIRST));
    }

    @Test
    void shouldThrowWhenPlayerIsNull() {
        assertThrows(NullPointerException.class, () -> tiebreak.score(null));
    }

    private void scorePoints(PlayerSide player, int count) {
        for (int i = 0; i < count; i++) {
            tiebreak.score(player);
        }
    }

    private void reachSixAll() {
        for (int i = 0; i < 6; i++) {
            tiebreak.score(PlayerSide.FIRST);
            tiebreak.score(PlayerSide.SECOND);
        }
    }
}
