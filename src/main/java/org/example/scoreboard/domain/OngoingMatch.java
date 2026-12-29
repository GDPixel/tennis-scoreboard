package org.example.scoreboard.domain;

import lombok.Getter;

import java.util.Objects;

public class OngoingMatch {
    private static final int SETS_TO_WIN = 2;

    @Getter
    private final String firstPlayerName;

    @Getter
    private final String secondPlayerName;

    private PlayerSide winner;
    private int firstPlayerSets = 0;
    private int secondPlayerSets = 0;
    private TennisSet currentSet = new TennisSet();

    public OngoingMatch(String firstPlayerName, String secondPlayerName) {
        String normalizedFirstName = validateName(firstPlayerName, "firstPlayerName");
        String normalizedSecondName = validateName(secondPlayerName, "secondPlayerName");

        if (normalizedFirstName.equalsIgnoreCase(normalizedSecondName)) {
            throw new IllegalArgumentException("Player names must not be the same");
        }

        this.firstPlayerName = normalizedFirstName;
        this.secondPlayerName = normalizedSecondName;
    }

    public void score(String playerName) {
        if (winner != null) {
            throw new IllegalStateException("Match is already finished");
        }

        PlayerSide scorer = resolvePlayerSide(playerName);
        currentSet.score(scorer);

        if (currentSet.getWinner().isPresent()) {
            handleSetWin(scorer);
        }
    }

    public String getWinnerName() {
        if (winner == null) {
            return null;
        } else if (winner == PlayerSide.FIRST) {
            return firstPlayerName;
        } else {
            return secondPlayerName;
        }
    }

    public int getSets(PlayerSide player) {
        Objects.requireNonNull(player, "Player must not be null");
        return player == PlayerSide.FIRST ? firstPlayerSets : secondPlayerSets;
    }

    public int getGames(PlayerSide player) {
        Objects.requireNonNull(player, "Player must not be null");
        return currentSet.getGames(player);
    }

    public Point getPoints(PlayerSide player) {
        Objects.requireNonNull(player, "Player must not be null");
        return currentSet.getPoints(player);
    }

    public Integer getTieBreakPoints(PlayerSide player) {
        Objects.requireNonNull(player, "Player must not be null");
        return currentSet.getTieBreakPoints(player);
    }

    private PlayerSide resolvePlayerSide(String playerName) {
        Objects.requireNonNull(playerName, "Player name must not be null");
        String normalizedName = playerName.strip();

        if (firstPlayerName.equalsIgnoreCase(normalizedName)) {
            return PlayerSide.FIRST;
        } else if (secondPlayerName.equalsIgnoreCase(normalizedName)) {
            return PlayerSide.SECOND;
        } else {
            throw new IllegalArgumentException("Player is not participating in this match: " + playerName);
        }
    }

    private void handleSetWin(PlayerSide player) {
        incrementSets(player);

        if (getSets(player) == SETS_TO_WIN) {
            winner = player;
        } else {
            currentSet = new TennisSet();
        }
    }

    private void incrementSets(PlayerSide player) {
        if (player == PlayerSide.FIRST) {
            firstPlayerSets++;
        } else {
            secondPlayerSets++;
        }
    }

    private static String validateName(String name, String fieldName) {
        Objects.requireNonNull(name, fieldName + " must not be null");
        String normalized = name.strip();
        if (normalized.isBlank()) {
            throw new IllegalArgumentException(fieldName + " must not be blank");
        }
        return normalized;
    }
}
