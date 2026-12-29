package org.example.scoreboard.repository;

import lombok.AllArgsConstructor;
import org.example.scoreboard.entity.Match;
import org.hibernate.SessionFactory;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@AllArgsConstructor
@Repository
public class HibernateMatchRepository implements MatchRepository {
    private static final String FIND_ALL_HQL = """
            FROM Match m
            JOIN FETCH m.player1
            JOIN FETCH m.player2
            JOIN FETCH m.winner
            """;

    private final SessionFactory sessionFactory;

    @Override
    public Optional<Match> findById(Integer id) {
        return Optional.ofNullable(sessionFactory.getCurrentSession().get(Match.class, id));
    }

    @Override
    public List<Match> findAll() {
        return sessionFactory.getCurrentSession()
                .createQuery(FIND_ALL_HQL, Match.class)
                .getResultList();
    }

    @Override
    public void save(Match match) {
        sessionFactory.getCurrentSession().persist(match);
    }
}
