package org.example.scoreboard.repository;

import lombok.AllArgsConstructor;
import org.example.scoreboard.entity.Player;
import org.hibernate.SessionFactory;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@AllArgsConstructor
@Repository
public class HibernatePlayerRepository implements PlayerRepository {
    private final SessionFactory sessionFactory;

    @Override
    public Optional<Player> findById(Integer id) {
        return Optional.ofNullable(sessionFactory.getCurrentSession().get(Player.class, id));
    }

    @Override
    public Optional<Player> findByName(String name) {
        return sessionFactory.getCurrentSession()
                .createQuery("select p from Player p where name = :name", Player.class)
                .setParameter("name", name)
                .uniqueResultOptional();
    }

    @Override
    public List<Player> findAll() {
        return sessionFactory.getCurrentSession()
                .createQuery("select p from Player p", Player.class)
                .getResultList();
    }

    @Override
    public Player save(Player player) {
        sessionFactory.getCurrentSession().persist(player);
        return player;
    }
}
