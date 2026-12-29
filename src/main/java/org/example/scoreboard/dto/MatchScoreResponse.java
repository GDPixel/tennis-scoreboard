package org.example.scoreboard.dto;

public record MatchScoreResponse(PlayerScoreDto firstPlayer, PlayerScoreDto secondPlayer, String winnerName) {
}
