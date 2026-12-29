package org.example.scoreboard.domain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class OngoingMatchTest {
    private static final String FIRST_PLAYER_NAME = "Bob";
    private static final String SECOND_PLAYER_NAME = "Tom";
    private OngoingMatch ongoingMatch;

    @BeforeEach
    void setUp() {
        ongoingMatch = new OngoingMatch(FIRST_PLAYER_NAME, SECOND_PLAYER_NAME);
    }

    @Test
    void shouldStartWithZeroSetsAndNoWinner() {
        assertEquals(0, ongoingMatch.getSets(PlayerSide.FIRST));
        assertEquals(0, ongoingMatch.getSets(PlayerSide.SECOND));
        assertNull(ongoingMatch.getWinnerName());
    }

    @Test
    void shouldScoreIgnoringCaseAndWhitespace() {
        assertEquals(Point.ZERO, ongoingMatch.getPoints(PlayerSide.FIRST));

        ongoingMatch.score("   BoB    ");
        assertEquals(Point.FIFTEEN, ongoingMatch.getPoints(PlayerSide.FIRST));
    }

    @Test
    void shouldWinForFirstPlayer() {
        winSet(FIRST_PLAYER_NAME);
        assertEquals(1, ongoingMatch.getSets(PlayerSide.FIRST));
        assertEquals(0, ongoingMatch.getSets(PlayerSide.SECOND));
        assertNull(ongoingMatch.getWinnerName());

        winSet(FIRST_PLAYER_NAME);
        assertEquals(2, ongoingMatch.getSets(PlayerSide.FIRST));
        assertEquals(0, ongoingMatch.getSets(PlayerSide.SECOND));
        assertEquals(FIRST_PLAYER_NAME, ongoingMatch.getWinnerName());
    }

    @Test
    void shouldWinForSecondPlayer() {
        winSet(SECOND_PLAYER_NAME);
        winSet(SECOND_PLAYER_NAME);
        assertEquals(SECOND_PLAYER_NAME, ongoingMatch.getWinnerName());
    }


    @Test
    void shouldThrowWhenScoringAfterMatchFinished() {
        winSet(FIRST_PLAYER_NAME);
        winSet(FIRST_PLAYER_NAME);
        assertThrows(IllegalStateException.class, () -> ongoingMatch.score(FIRST_PLAYER_NAME));
    }

    @Test
    void shouldThrowWhenScoringUnknownPlayer() {
        assertThrows(IllegalArgumentException.class, () -> ongoingMatch.score("John"));
    }


    @Test
    void shouldThrowWhenPlayerNameIsBlank() {
        assertAll(
                () -> assertThrows(IllegalArgumentException.class, () -> new OngoingMatch("   ", "")),
                () -> assertThrows(IllegalArgumentException.class, () -> new OngoingMatch("Bob", "    ")),
                () -> assertThrows(IllegalArgumentException.class, () -> new OngoingMatch("     ", "Tom"))
        );
    }

    @Test
    void shouldThrowWhenPlayerNamesAreEqualIgnoringCase() {
        assertThrows(IllegalArgumentException.class, () -> new OngoingMatch("Bob", "boB"));
    }

    private void scorePoints(String playerName, int count) {
        for (int i = 0; i < count; i++) {
            ongoingMatch.score(playerName);
        }
    }

    private void winGame(String playerName) {
        scorePoints(playerName, 4);
    }

    private void winSet(String playerName) {
        for (int i = 0; i < 6; i++) {
            winGame(playerName);
        }
    }
}
