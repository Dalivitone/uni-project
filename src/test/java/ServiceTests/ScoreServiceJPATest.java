package ServiceTests;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;
import sk.tuke.gamestudio.entity.Score;
import sk.tuke.gamestudio.server.GameStudioServer;
import sk.tuke.gamestudio.service.ScoreService;
import static org.junit.Assert.*;
import java.util.Date;
import java.util.List;

@RunWith(SpringRunner.class)
@SpringBootTest(classes = GameStudioServer.class)
public class ScoreServiceJPATest {
    @Autowired
    private ScoreService scoreService;

    @Before
    public void setUp() {
        scoreService.reset();
    }

    @Test
    public void testAddAndGetScore() {
        Score score1 = new Score("TapTiles", "who", 100, new Date());
        Score score2 = new Score("TapTiles", "name", 150, new Date());
        scoreService.addScore(score1);
        scoreService.addScore(score2);
        List<Score> topScores = scoreService.getTopScores("TapTiles");
        assertEquals(2, topScores.size());
        assertEquals("name", topScores.get(0).getPlayer());
        assertEquals("who", topScores.get(1).getPlayer());
    }

    @Test
    public void testResetScore() {
        Score score = new Score("TapTiles", "noname", 200, new Date());
        scoreService.addScore(score);
        assertFalse(scoreService.getTopScores("TapTiles").isEmpty());
        scoreService.reset();
        assertTrue(scoreService.getTopScores("TapTiles").isEmpty());
    }

}
