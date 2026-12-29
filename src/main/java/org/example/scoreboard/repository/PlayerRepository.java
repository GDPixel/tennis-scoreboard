package org.example.scoreboard.repository;

import org.example.scoreboard.entity.Player;

import java.util.List;
import java.util.Optional;

public interface PlayerRepository {
    Optional<Player> findById(Integer id);

    Optional<Player> findByName(String name);

    List<Player> findAll();

    Player save(Player player);
}
