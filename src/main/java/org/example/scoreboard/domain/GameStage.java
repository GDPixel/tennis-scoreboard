package org.example.scoreboard.domain;

import java.util.Optional;

public interface GameStage {
    void score(PlayerSide playerSide);
    Optional<PlayerSide> getWinner();

    default Point getPoints(PlayerSide side) {
        return null;
    }

    default Integer getTieBreakPoints(PlayerSide side) {
        return null;
    }
}