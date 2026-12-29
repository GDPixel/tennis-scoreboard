package org.example.scoreboard.service;

import lombok.RequiredArgsConstructor;
import org.example.scoreboard.domain.OngoingMatch;
import org.example.scoreboard.entity.Match;
import org.example.scoreboard.entity.Player;
import org.example.scoreboard.exception.MatchStillGoingException;
import org.example.scoreboard.repository.MatchRepository;
import org.example.scoreboard.repository.PlayerRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Objects;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class MatchService {
    private final MatchRepository matchRepository;
    private final PlayerRepository playerRepository;

    @Transactional
    public void saveMatch(OngoingMatch match) {
        Objects.requireNonNull(match, "Match must not be null");
        if (match.getWinnerName() == null) {
            throw new MatchStillGoingException("Match Still going");
        }

        Player firstPlayer = findOrCreate(match.getFirstPlayerName());
        Player secondPlayer = findOrCreate(match.getSecondPlayerName());

        Player winner;
        if (match.getWinnerName().equalsIgnoreCase(firstPlayer.getName())) {
            winner = firstPlayer;
        } else {
            winner = secondPlayer;
        }

        Match matchToSave = new Match(firstPlayer, secondPlayer, winner);
        matchRepository.save(matchToSave);
    }

    private Player findOrCreate(String playerName) {
        Optional<Player> result = playerRepository.findByName(playerName);
        return result.orElseGet(() -> playerRepository.save(new Player(playerName)));
    }
}
