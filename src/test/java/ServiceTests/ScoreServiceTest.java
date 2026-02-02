package ServiceTests;

import org.junit.Before;
import org.junit.Test;
import sk.tuke.gamestudio.entity.Score;
import sk.tuke.gamestudio.service.ScoreService;
import sk.tuke.gamestudio.service.ScoreServiceJDBC;

import java.util.Date;
import java.util.List;

import static org.junit.Assert.*;

public class ScoreServiceTest {
    private ScoreService scoreService;

    @Before
    public void setUp() {
        scoreService = new ScoreServiceJDBC();
        scoreService.reset();
    }

    @Test
    public void testAddScore() {
        Score score1 = new Score("game", "player", 100, new Date());
        scoreService.addScore(score1);
        Score score2 = new Score("game", "player1", 200, new Date());
        scoreService.addScore(score2);
        assertEquals(2, scoreService.getTopScores("game").size());
        scoreService.reset();
    }

    @Test
    public void testNoScore() {
        List<Score> score = scoreService.getTopScores("game");
        assertEquals(0, score.size());
    }
}
