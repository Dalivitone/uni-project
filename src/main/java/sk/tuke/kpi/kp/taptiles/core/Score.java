package sk.tuke.kpi.kp.taptiles.core;

public class Score {
    // why does this exist?
    private int score;
    private final int SCORE_INCREMENT = 5;
    private final int SCORE_DECREMENT = 3;

    public Score() {
        this.score = 0;
    }

    public void update(boolean isPairable) {
        if(isPairable) {
            score += SCORE_INCREMENT;
        } else {
            score -= SCORE_DECREMENT;
        }
    }

    public int getScore() {
        return score;
    }

    public void reset() {
        score = 0;
    }

}
