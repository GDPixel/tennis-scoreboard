package org.example.scoreboard.domain;

import lombok.Getter;

import java.util.Objects;
import java.util.Optional;

public class Game {

    @Getter
    private Point firstPlayerPoints;

    @Getter
    private Point secondPlayerPoints;

    private PlayerSide winner;

    public Game() {
        firstPlayerPoints = Point.ZERO;
        secondPlayerPoints = Point.ZERO;
        winner = null;
    }

    public void score(PlayerSide player) {
        Objects.requireNonNull(player, "Player must not be null");
        if (winner != null) {
            throw new IllegalStateException("Game is already finished");
        }

        Point scorerPoints;
        Point opponentPoints;

        if (player == PlayerSide.FIRST) {
            scorerPoints = firstPlayerPoints;
            opponentPoints = secondPlayerPoints;
        } else {
            scorerPoints = secondPlayerPoints;
            opponentPoints = firstPlayerPoints;
        }

        switch (scorerPoints) {
            case Point.ZERO -> scorerPoints = Point.FIFTEEN;
            case Point.FIFTEEN -> scorerPoints = Point.THIRTY;
            case Point.THIRTY -> scorerPoints = Point.FORTY;
            case Point.FORTY -> {
                if (opponentPoints == Point.FORTY) {
                    scorerPoints = Point.ADVANTAGE;
                } else if (opponentPoints == Point.ADVANTAGE) {
                    opponentPoints = Point.FORTY;
                } else {
                    winner = player;
                }
            }
            case Point.ADVANTAGE -> winner = player;
        }

        if (player == PlayerSide.FIRST) {
            firstPlayerPoints = scorerPoints;
            secondPlayerPoints = opponentPoints;
        } else {
            firstPlayerPoints = opponentPoints;
            secondPlayerPoints = scorerPoints;
        }
    }

    public Optional<PlayerSide> getWinner() {
        return Optional.ofNullable(winner);
    }
}