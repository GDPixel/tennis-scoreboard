package org.example.scoreboard.controller;

import lombok.extern.slf4j.Slf4j;
import org.example.scoreboard.dto.ErrorMessage;
import org.example.scoreboard.exception.MatchNotFoundException;
import org.example.scoreboard.exception.MatchStillGoingException;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MatchNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ErrorMessage handleMatchNotFound(MatchNotFoundException ex) {
        log.warn("Match not found: {}", ex.getUuid());
        return new ErrorMessage(ex.getMessage());
    }

    @ExceptionHandler(MatchStillGoingException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public ErrorMessage handleMatchStillGoing(MatchStillGoingException ex) {
        log.warn("Match is still going: {}", ex.getUuid());
        return new ErrorMessage(ex.getMessage());

    }

    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public ErrorMessage handleUnexpected(Exception ex) {
        log.error("Unexpected server error", ex);
        return new ErrorMessage("Internal Server Error");
    }
}
