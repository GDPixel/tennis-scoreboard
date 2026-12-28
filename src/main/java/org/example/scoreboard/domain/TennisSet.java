package org.example.scoreboard.domain;

import java.util.Objects;
import java.util.Optional;

public class TennisSet {
    private static final int GAMES_TO_WIN = 6;
    private static final int MIN_GAME_DIFFERENCE = 2;

    private GameStage currentGame = new Game();
    private int firstPlayerGames = 0;
    private int secondPlayerGames = 0;
    private PlayerSide winner;

    public void score(PlayerSide player) {
        Objects.requireNonNull(player, "Player must not be null");
        if (winner != null) {
            throw new IllegalStateException("Set is already finished");
        }

        currentGame.score(player);

        if (currentGame.getWinner().isPresent()) {
            handleGameWin(player);
        }
    }

    public Optional<PlayerSide> getWinner() {
        return Optional.ofNullable(winner);
    }

    public int getGames(PlayerSide player) {
        Objects.requireNonNull(player, "Player must not be null");
        return player == PlayerSide.FIRST ? firstPlayerGames : secondPlayerGames;
    }

    public Point getPoints(PlayerSide player) {
        Objects.requireNonNull(player, "Player must not be null");
        return currentGame.getPoints(player);
    }

    public Integer getTieBreakPoints(PlayerSide player) {
        Objects.requireNonNull(player, "Player must not be null");
        return currentGame.getTieBreakPoints(player);
    }

    private void handleGameWin(PlayerSide player) {
        incrementGames(player);

        int scorerGames = getGames(player);
        int opponentGames = getGames(player.opposite());

        if (currentGame instanceof TieBreak || isWinningScore(scorerGames, opponentGames)) {
            winner = player;
            return;
        }

        if (isTieBreakScore(scorerGames, opponentGames)) {
            currentGame = new TieBreak();
        } else {
            currentGame = new Game();
        }
    }

    private void incrementGames(PlayerSide player) {
        if (player == PlayerSide.FIRST) {
            firstPlayerGames++;
        } else {
            secondPlayerGames++;
        }
    }

    private boolean isWinningScore(int scorerGames, int opponentGames) {
        return scorerGames >= GAMES_TO_WIN && scorerGames - opponentGames >= MIN_GAME_DIFFERENCE;
    }

    private boolean isTieBreakScore(int scorerGames, int opponentGames) {
        return scorerGames == GAMES_TO_WIN && opponentGames == GAMES_TO_WIN;
    }
}

