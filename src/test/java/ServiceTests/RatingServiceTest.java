package ServiceTests;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;
import sk.tuke.gamestudio.entity.Rating;
import sk.tuke.gamestudio.service.RatingService;
import sk.tuke.gamestudio.service.RatingServiceJDBC;

import java.util.Date;


public class RatingServiceTest {
    private RatingService ratingService;

    @Before
    public void setUp() {
        ratingService = new RatingServiceJDBC();
        ratingService.reset();
    }

    @Test
    public void testAddRating() {
        Rating rating1 = new Rating("player", "game", 5, new Date());
        ratingService.setRating(rating1);
        Rating rating2 = new Rating("player1", "game", 4, new Date());
        ratingService.setRating(rating2);
        assertEquals(4, ratingService.getAverageRating("game"));
        ratingService.reset();
    }

    @Test
    public void testNoRating() {
        assertEquals(0, ratingService.getAverageRating("game"));
    }
}
