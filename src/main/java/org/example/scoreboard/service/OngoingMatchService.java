package org.example.scoreboard.service;

import lombok.RequiredArgsConstructor;
import org.example.scoreboard.domain.OngoingMatch;
import org.example.scoreboard.dto.MatchScoreResponse;
import org.example.scoreboard.dto.MatchCreatedResponse;
import org.springframework.stereotype.Service;

import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Service
@RequiredArgsConstructor
public class OngoingMatchService {
    private final ConcurrentHashMap<UUID, OngoingMatch> ongoingMatches = new ConcurrentHashMap<>();

    public MatchCreatedResponse createMatch(String firstPlayerName, String secondPlayerName) {
        //TODO проверить имена чтобы были и не были одинаковыми
        UUID id = UUID.randomUUID();
        OngoingMatch match = new OngoingMatch(firstPlayerName, secondPlayerName);
        ongoingMatches.put(id, match);

        return new MatchCreatedResponse(id);
    }

    public MatchScoreResponse scorePoint(UUID matchId, String playerName) {
        OngoingMatch match = ongoingMatches.get(matchId);
        match.scorePoint(playerName);

        //TODO if match has finished remove by UUID

        //TODO use mapstruct for dto
        return new MatchScoreResponse(match);
    }

    public MatchScoreResponse getOngoingMatch(UUID matchId) {
        OngoingMatch match = ongoingMatches.get(matchId);
        //TODO use mapstruct for dto
        return new MatchScoreResponse(match);
    }
}
