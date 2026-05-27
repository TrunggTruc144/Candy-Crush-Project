public class ScoreManager {
    private int score;

    public ScoreManager() {
        score = 0;
    }

    public void addScore(int matchedCandies) {
        score += matchedCandies * 10;
    }

    public void resetScore() {
        score = 0;
    }

    public int getScore() {
        return score;
    }

    public void setScore(int score) {
        this.score = score;
    }
}
