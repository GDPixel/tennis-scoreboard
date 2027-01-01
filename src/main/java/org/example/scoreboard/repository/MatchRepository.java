package org.example.scoreboard.repository;

import org.example.scoreboard.entity.Match;

import java.util.List;
import java.util.Optional;

public interface MatchRepository {
    Optional<Match> findById(Long id);

    List<Match> findAll(String playerName, int page, int pageSize);

    long countAll(String playerName);

    void save(Match match);
}

