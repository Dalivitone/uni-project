package CoreTests;

import org.junit.Test;
import sk.tuke.kpi.kp.taptiles.core.GameScore;

import static org.junit.jupiter.api.Assertions.*;

public class ScoreTest {
    @Test
    public void testScoreIncrement() {
        GameScore score = new GameScore();
        score.update(true);
        assertEquals(5, score.getScore());
    }

    @Test
    public void testScoreDecrement() {
        GameScore score = new GameScore();
        score.update(false);
        assertEquals(0, score.getScore());
    }

    @Test
    public void testScoreReset() {
        GameScore score = new GameScore();
        score.update(true);
        score.reset();
        assertEquals(0, score.getScore());
    }
}
