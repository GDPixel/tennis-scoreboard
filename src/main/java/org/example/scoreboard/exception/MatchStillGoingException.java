package org.example.scoreboard.exception;

public class MatchStillGoingException extends RuntimeException {
    public MatchStillGoingException(String message) {
        super(message);
    }
}
