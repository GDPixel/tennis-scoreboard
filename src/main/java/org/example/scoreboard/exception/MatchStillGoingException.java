package org.example.scoreboard.exception;

import lombok.Getter;

import java.util.UUID;

@Getter
public class MatchStillGoingException extends RuntimeException {
    private final UUID uuid;
    public MatchStillGoingException(UUID uuid) {
        super("Match is still going");
        this.uuid = uuid;
    }
}
