package org.example.scoreboard.domain;

import java.util.Objects;
import java.util.Optional;

public class Game implements GameStage {
    private Point firstPlayerPoints = Point.ZERO;
    private Point secondPlayerPoints = Point.ZERO;
    private PlayerSide winner;

    @Override
    public void score(PlayerSide player) {
        Objects.requireNonNull(player, "Player must not be null");
        if (winner != null) {
            throw new IllegalStateException("Game is already finished");
        }

        Point scorerPoints = getPoints(player);
        Point opponentPoints = getPoints(player.opposite());

        switch (scorerPoints) {
            case ZERO -> setPoints(player, Point.FIFTEEN);
            case FIFTEEN -> setPoints(player, Point.THIRTY);
            case THIRTY -> setPoints(player, Point.FORTY);
            case FORTY -> handleFortyPoint(player, opponentPoints);
            case ADVANTAGE -> winner = player;
        }
    }

    @Override
    public Optional<PlayerSide> getWinner() {
        return Optional.ofNullable(winner);
    }

    @Override
    public Point getPoints(PlayerSide player) {
        Objects.requireNonNull(player, "Player must not be null");
        return player == PlayerSide.FIRST ? firstPlayerPoints : secondPlayerPoints;
    }

    private void setPoints(PlayerSide player, Point points) {
        if (player == PlayerSide.FIRST) {
            firstPlayerPoints = points;
        } else {
            secondPlayerPoints = points;
        }
    }

    private void handleFortyPoint(PlayerSide player, Point opponentPoints) {
        if (opponentPoints == Point.FORTY) {
            setPoints(player, Point.ADVANTAGE);
        } else if (opponentPoints == Point.ADVANTAGE) {
            setPoints(player.opposite(), Point.FORTY);
        } else {
            winner = player;
        }
    }
}