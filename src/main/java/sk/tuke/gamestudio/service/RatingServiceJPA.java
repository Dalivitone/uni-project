package sk.tuke.gamestudio.service;

import sk.tuke.gamestudio.entity.Rating;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.transaction.Transactional;
import java.util.List;

@Transactional
public class RatingServiceJPA implements RatingService {
    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public void setRating(Rating rating) {
        entityManager.persist(rating);
    }

    @Override
    public int getAverageRating(String game) {
        List<Double> results = entityManager.createNamedQuery("Rating.getAverageRating", Double.class).setParameter("game", game).getResultList();
        if (results.isEmpty() || results.get(0) == null) {
            return 0;
        } else {
            return results.get(0).intValue();
        }
    }

    @Override
    public int getRating(String game, String player) {
        List<Integer> list = entityManager.createNamedQuery("Rating.getRating", Integer.class).setParameter("game", game).setParameter("player", player).getResultList();
        if (list.isEmpty()) {
            return 0;
        } else {
            return list.get(0);
        }
    }

    @Override
    public void reset() {
        entityManager.createNamedQuery("Rating.resetRatings").executeUpdate();
    }
}