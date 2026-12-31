package org.example.scoreboard.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.scoreboard.domain.OngoingMatch;
import org.example.scoreboard.dto.MatchScoreResponse;
import org.example.scoreboard.dto.MatchCreatedResponse;
import org.example.scoreboard.exception.MatchNotFoundException;
import org.example.scoreboard.mapper.MatchScoreMapper;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Service
@Slf4j
@RequiredArgsConstructor
public class OngoingMatchService {
    private final Map<UUID, OngoingMatch> ongoingMatches = new ConcurrentHashMap<>();
    private final MatchScoreMapper matchScoreMapper;
    private final MatchService matchService;

    public MatchCreatedResponse createMatch(String firstPlayerName, String secondPlayerName) {
        UUID id = UUID.randomUUID();
        OngoingMatch match = new OngoingMatch(firstPlayerName, secondPlayerName);
        ongoingMatches.put(id, match);

        log.info("Match created: id={}, player1={} vs player2={}",
                id, match.getFirstPlayerName(), match.getSecondPlayerName());

        return new MatchCreatedResponse(id);
    }

    public MatchScoreResponse scorePoint(UUID matchId, String playerName) {
        OngoingMatch match = findMatchOrThrow(matchId);
        match.score(playerName);

        if (match.getWinnerName() != null) {
            matchService.saveMatch(matchId, match);
            ongoingMatches.remove(matchId);
        }
        return matchScoreMapper.toDto(match);
    }

    public MatchScoreResponse getOngoingMatch(UUID matchId) {
        OngoingMatch match = findMatchOrThrow(matchId);
        return matchScoreMapper.toDto(match);
    }

    private OngoingMatch findMatchOrThrow(UUID matchId) {
        Objects.requireNonNull(matchId, "Match id cannot be null");
        OngoingMatch match = ongoingMatches.get(matchId);
        if (match == null) {
            throw new MatchNotFoundException(matchId);
        }
        return match;
    }


}
