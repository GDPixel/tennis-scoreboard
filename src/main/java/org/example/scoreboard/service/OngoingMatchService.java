package org.example.scoreboard.service;

import lombok.RequiredArgsConstructor;
import org.example.scoreboard.domain.OngoingMatch;
import org.example.scoreboard.dto.MatchScoreResponse;
import org.example.scoreboard.dto.MatchCreatedResponse;
import org.example.scoreboard.mapper.MatchScoreMapper;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Service
@RequiredArgsConstructor
public class OngoingMatchService {
    private final Map<UUID, OngoingMatch> ongoingMatches = new ConcurrentHashMap<>();
    private final MatchScoreMapper matchScoreMapper;
    private final MatchService matchService;

    public MatchCreatedResponse createMatch(String firstPlayerName, String secondPlayerName) {
        UUID id = UUID.randomUUID();
        OngoingMatch match = new OngoingMatch(firstPlayerName, secondPlayerName);
        ongoingMatches.put(id, match);

        return new MatchCreatedResponse(id);
    }

    public MatchScoreResponse scorePoint(UUID matchId, String playerName) {
        OngoingMatch match = ongoingMatches.get(matchId);
        match.score(playerName);

        if (match.getWinnerName() != null) {
            matchService.saveMatch(match);
            ongoingMatches.remove(matchId);
        }
        return matchScoreMapper.toDto(match);
    }

    public MatchScoreResponse getOngoingMatch(UUID matchId) {
        OngoingMatch match = ongoingMatches.get(matchId);

        return matchScoreMapper.toDto(match);
    }
}
