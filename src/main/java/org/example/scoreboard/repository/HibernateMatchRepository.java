package org.example.scoreboard.repository;

import lombok.AllArgsConstructor;
import org.example.scoreboard.entity.Match;
import org.hibernate.SessionFactory;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@AllArgsConstructor
public class HibernateMatchRepository implements MatchRepository {
    private static final String FIND_ALL_HQL = """
            from Match m
            join fetch m.firstPlayer
            join fetch m.secondPlayer
            join fetch m.winner
            order by m.id desc
            """;

    private static final String FIND_ALL_FILTER_HQL = """
            from Match m
            join fetch m.firstPlayer
            join fetch m.secondPlayer
            join fetch m.winner
            where m.firstPlayer.name = :playerName
                or m.secondPlayer.name = :playerName
            order by m.id desc
            """;

    private static final String COUNT_ALL_HQL = """
            select count(m)
            from Match m
            """;

    private static final String COUNT_ALL_FILTER_HQL = COUNT_ALL_HQL + """
            where m.firstPlayer.name = :playerName
                  or m.secondPlayer.name = :playerName
            """;

    private final SessionFactory sessionFactory;

    @Override
    public Optional<Match> findById(Long id) {
        return Optional.ofNullable(sessionFactory.getCurrentSession().get(Match.class, id));
    }

    @Override
    public List<Match> findAll(String playerName, int page, int pageSize) {
        int offset = Math.multiplyExact(page - 1, pageSize);

        if (hasFilter(playerName)) {
            return sessionFactory.getCurrentSession()
                    .createQuery(FIND_ALL_FILTER_HQL, Match.class)
                    .setParameter("playerName", playerName.strip())
                    .setFirstResult(offset)
                    .setMaxResults(pageSize)
                    .getResultList();
        } else {
            return sessionFactory.getCurrentSession()
                    .createQuery(FIND_ALL_HQL, Match.class)
                    .setFirstResult(offset)
                    .setMaxResults(pageSize)
                    .getResultList();
        }
    }

    @Override
    public long countAll(String playerName) {
        if (hasFilter(playerName)) {
            return sessionFactory.getCurrentSession()
                    .createQuery(COUNT_ALL_FILTER_HQL, Long.class)
                    .setParameter("playerName", playerName.strip())
                    .getSingleResult();
        } else {
            return sessionFactory.getCurrentSession()
                    .createQuery(COUNT_ALL_HQL, Long.class)
                    .getSingleResult();
        }
    }

    @Override
    public void save(Match match) {
        sessionFactory.getCurrentSession().persist(match);
    }

    private boolean hasFilter(String playerName) {
        return playerName != null && !playerName.isBlank();

    }
}
