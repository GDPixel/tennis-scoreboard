package org.example.scoreboard.exception;

import lombok.Getter;

import java.util.UUID;

@Getter
public class MatchNotFoundException extends RuntimeException {
    private final UUID uuid;
    public MatchNotFoundException(UUID uuid) {
        super("Match not found");
        this.uuid = uuid;
    }
}
