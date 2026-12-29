package org.example.scoreboard.repository;

import org.example.scoreboard.entity.Match;

import java.util.List;
import java.util.Optional;

public interface MatchRepository {
    Optional<Match> findById(Integer id);
    List<Match> findAll();
    void save(Match match);
}

