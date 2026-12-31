package org.example.scoreboard.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.scoreboard.domain.OngoingMatch;
import org.example.scoreboard.entity.Match;
import org.example.scoreboard.entity.Player;
import org.example.scoreboard.exception.MatchStillGoingException;
import org.example.scoreboard.repository.MatchRepository;
import org.example.scoreboard.repository.PlayerRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Objects;
import java.util.UUID;

@Service
@Slf4j
@RequiredArgsConstructor
public class MatchService {
    private final MatchRepository matchRepository;
    private final PlayerRepository playerRepository;

    @Transactional
    public void saveMatch(UUID matchId, OngoingMatch match) {
        Objects.requireNonNull(match, "Match must not be null");
        if (match.getWinnerName() == null) {
            throw new MatchStillGoingException(matchId);
        }

        Player firstPlayer = findOrCreate(match.getFirstPlayerName());
        Player secondPlayer = findOrCreate(match.getSecondPlayerName());
        Player winner = match.getWinnerName().equalsIgnoreCase(firstPlayer.getName())
                ? firstPlayer
                : secondPlayer;

        Match matchToSave = new Match(firstPlayer, secondPlayer, winner);
        matchRepository.save(matchToSave);

        log.info("Match saved: id={}, firstPlayer={}, secondPlayer={}, winner={}",
                matchToSave.getId(), firstPlayer.getName(), secondPlayer.getName(), winner.getName());
    }

    private Player findOrCreate(String playerName) {
        return playerRepository.findByName(playerName)
                .map(existing -> {
                    log.debug("Player found: id={}, name={}", existing.getId(), existing.getName());
                    return existing;
                })
                .orElseGet(() -> {
                    Player created = playerRepository.save(new Player(playerName));
                    log.debug("Player created: id={}, name={}", created.getId(), created.getName());
                    return created;
                });
    }
}
