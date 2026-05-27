public class GameModel {
    private Board board;
    private ScoreManager scoreManager;
    private MoveManager moveManager;
    private Position selectedPosition;
    private boolean gameOver;

    public GameModel() {
        board = new Board();
        scoreManager = new ScoreManager();
        moveManager = new MoveManager();
        selectedPosition = null;
        gameOver = false;
    }

    public void resetGame() {
        board.generateBoard();
        scoreManager.resetScore();
        moveManager.resetMoves();
        selectedPosition = null;
        gameOver = false;
    }

    public Board getBoard() {
        return board;
    }

    public ScoreManager getScoreManager() {
        return scoreManager;
    }

    public MoveManager getMoveManager() {
        return moveManager;
    }

    public int getScore() {
        return scoreManager.getScore();
    }

    public int getMoves() {
        return moveManager.getMoves();
    }

    public Position getSelectedPosition() {
        return selectedPosition;
    }

    public void setSelectedPosition(Position selectedPosition) {
        this.selectedPosition = selectedPosition;
    }

    public boolean isGameOver() {
        return gameOver;
    }

    public void setGameOver(boolean gameOver) {
        this.gameOver = gameOver;
    }
}
