package org.example.scoreboard.domain;

import lombok.Getter;
import lombok.Setter;

@Getter
public class PlayerScore {
    private final String playerName;

    @Setter
    private Point points;

    @Setter
    private int games;

    @Setter
    private int sets;

    @Setter
    private Integer tieBreakPoints;

    public PlayerScore(String playerName) {
        this(playerName, Point.ZERO, 0, 0);
    }

    public PlayerScore(String playerName, Point points, int games, int sets) {
        this.playerName = playerName;
        this.points = points;
        this.games = games;
        this.sets = sets;
        this.tieBreakPoints = null;
    }


}
