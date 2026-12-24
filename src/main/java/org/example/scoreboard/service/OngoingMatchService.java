package org.example.scoreboard.service;

import lombok.RequiredArgsConstructor;
import org.example.scoreboard.domain.OngoingMatch;
import org.example.scoreboard.dto.MatchScoreResponse;
import org.example.scoreboard.dto.MatchCreatedResponse;
import org.example.scoreboard.dto.CreateMatchRequest;
import org.example.scoreboard.entity.Match;
import org.example.scoreboard.repository.MatchRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Service
@RequiredArgsConstructor
public class OngoingMatchService {
    private final MatchRepository matchRepository;

    private final ConcurrentHashMap<UUID, OngoingMatch> matchesInProgress = new ConcurrentHashMap<>();

    public MatchCreatedResponse createMatch(String firstPlayerName, String secondPlayerName) {
        //TODO проверить имена чтобы были и не были одинаковыми
        UUID id = UUID.randomUUID();
        OngoingMatch match = new OngoingMatch(firstPlayerName, secondPlayerName);
        matchesInProgress.put(id, match);

        return new MatchCreatedResponse(id);
    }

    public MatchScoreResponse scorePoint(UUID matchId, String playerName) {
        OngoingMatch match = matchesInProgress.get(matchId);
        //TODO playGameLogic
        match.setWinnerName(playerName);

        //TODO if match has finished remove by UUID

        //TODO use mapstruct for dto
        return new MatchScoreResponse(match.getFirstPlayerName(), match.getSecondPlayerName(), match.getWinnerName());
    }

    public MatchScoreResponse getInProgressMatch(UUID matchId) {
        OngoingMatch match = matchesInProgress.get(matchId);
        //TODO use mapstruct for dto
        return new MatchScoreResponse(match.getFirstPlayerName(), match.getSecondPlayerName(), match.getWinnerName());
    }
}
