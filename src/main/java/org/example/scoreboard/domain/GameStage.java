package org.example.scoreboard.domain;

import java.util.Optional;

public interface GameStage {
    void score(PlayerSide player);
    Optional<PlayerSide> getWinner();

    default Point getPoints(PlayerSide player) {
        return null;
    }

    default Integer getTieBreakPoints(PlayerSide player) {
        return null;
    }
}