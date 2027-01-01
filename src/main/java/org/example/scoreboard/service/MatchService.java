package org.example.scoreboard.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.scoreboard.domain.OngoingMatch;
import org.example.scoreboard.dto.FinishedMatchDto;
import org.example.scoreboard.dto.FinishedMatchesResponse;
import org.example.scoreboard.entity.Match;
import org.example.scoreboard.entity.Player;
import org.example.scoreboard.exception.MatchStillGoingException;
import org.example.scoreboard.mapper.FinishedMatchMapper;
import org.example.scoreboard.repository.MatchRepository;
import org.example.scoreboard.repository.PlayerRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

@Service
@Slf4j
@RequiredArgsConstructor
public class MatchService {
    private static final int PAGE_SIZE = 5;

    private final MatchRepository matchRepository;
    private final PlayerRepository playerRepository;
    private final FinishedMatchMapper finishedMatchMapper;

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

    @Transactional(readOnly = true)
    public FinishedMatchesResponse findMatchesByPlayerName(String playerName, int page) {
        if (page < 1) {
            throw new IllegalArgumentException("Page must be greater than 0");
        }

        long totalRecords = matchRepository.countAll(playerName);
        int totalPages = calculateTotalPages(totalRecords);

        if (totalPages == 0 || page > totalPages) {
            return new FinishedMatchesResponse(List.of(), page, totalPages);
        }

        List<FinishedMatchDto> matches = finishedMatchMapper.toDto(
                matchRepository.findAll(playerName, page, PAGE_SIZE)
        );
        return new FinishedMatchesResponse(matches, page, totalPages);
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

    private int calculateTotalPages(long totalRecords) {
        return totalRecords == 0 ? 0 : Math.toIntExact((totalRecords - 1) / PAGE_SIZE + 1);
    }
}
