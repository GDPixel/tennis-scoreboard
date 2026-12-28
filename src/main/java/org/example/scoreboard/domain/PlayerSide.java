package org.example.scoreboard.domain;

public enum PlayerSide {
    FIRST,
    SECOND;

    public PlayerSide opposite() {
        return this == FIRST ? SECOND : FIRST;
    }
}