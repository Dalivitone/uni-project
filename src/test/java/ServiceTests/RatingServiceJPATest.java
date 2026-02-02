package ServiceTests;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;
import sk.tuke.gamestudio.entity.Rating;
import sk.tuke.gamestudio.server.GameStudioServer;
import sk.tuke.gamestudio.service.RatingService;
import java.util.Date;
import static org.junit.Assert.*;

@RunWith(SpringRunner.class)
@SpringBootTest(classes = GameStudioServer.class)
public class RatingServiceJPATest {
    @Autowired
    private RatingService ratingService;

    @Before
    public void setUp() {
        ratingService.reset();
    }

    @Test
    public void testSetAndGetAverageRating() {
        Rating rating1 = new Rating("someone", "TapTiles", 5, new Date());
        Rating rating2 = new Rating("name", "TapTiles", 3, new Date());
        ratingService.setRating(rating1);
        ratingService.setRating(rating2);
        assertEquals(4, ratingService.getAverageRating("TapTiles"));
    }

    @Test
    public void testGetRatingForPlayer() {
        Rating rating = new Rating("nah", "TapTiles", 4, new Date());
        ratingService.setRating(rating);
        assertEquals(4, ratingService.getRating("TapTiles", "nah"));
    }

    @Test
    public void testResetRatings() {
        Rating rating = new Rating("name", "TapTiles", 5, new Date());
        ratingService.setRating(rating);
        assertNotEquals(0, ratingService.getAverageRating("TapTiles"));
        ratingService.reset();
        assertEquals(0, ratingService.getAverageRating("TapTiles"));
    }
}
