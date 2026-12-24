package org.example.scoreboard.domain;

import lombok.Getter;
import lombok.Setter;

public class OngoingMatch {

    @Getter
    private final String firstPlayerName;

    @Getter
    private final String secondPlayerName;

    @Getter
    @Setter
    private String winnerName;

    public OngoingMatch(String firstPlayerName, String secondPlayerName) {
        this.firstPlayerName = firstPlayerName;
        this.secondPlayerName = secondPlayerName;
        this.winnerName = null;
    }
}
