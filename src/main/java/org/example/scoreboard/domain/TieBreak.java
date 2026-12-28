package org.example.scoreboard.domain;

import java.util.Objects;
import java.util.Optional;

public class TieBreak implements GameStage {
    private static final int POINTS_TO_WIN = 7;
    private static final int MIN_POINT_DIFFERENCE = 2;

    private int firstPlayerPoints = 0;
    private int secondPlayerPoints = 0;
    private PlayerSide winner;

    @Override
    public void score(PlayerSide player) {
        Objects.requireNonNull(player, "Player must not be null");
        if (winner != null) {
            throw new IllegalStateException("TieBreak is already finished");
        }

        incrementPoints(player);

        int scorerPoints = getTieBreakPoints(player);
        int opponentPoints = getTieBreakPoints(player.opposite());
        if (isWinningScore(scorerPoints, opponentPoints)) {
            winner = player;
        }
    }

    @Override
    public Optional<PlayerSide> getWinner() {
        return Optional.ofNullable(winner);
    }

    @Override
    public Integer getTieBreakPoints(PlayerSide player) {
        Objects.requireNonNull(player, "Player must not be null");
        return player == PlayerSide.FIRST ? firstPlayerPoints : secondPlayerPoints;
    }

    private void incrementPoints(PlayerSide player) {
        if (player == PlayerSide.FIRST) {
            firstPlayerPoints++;
        } else {
            secondPlayerPoints++;
        }
    }

    private boolean isWinningScore(int scorerPoints, int opponentPoints) {
        return scorerPoints >= POINTS_TO_WIN && scorerPoints - opponentPoints >= MIN_POINT_DIFFERENCE;
    }
}
