public class GameState {
    private static boolean hasSavedGame = false;
    private static int savedScore = 0;
    private static int savedMoves = 20;
    private static int[][] savedBoard = new int[Board.SIZE][Board.SIZE];

    public static boolean hasSavedGame() {
        return hasSavedGame;
    }

    public static void save(GameModel model) {
        savedScore = model.getScore();
        savedMoves = model.getMoves();
        savedBoard = model.getBoard().copyCells();
        hasSavedGame = true;
    }

    public static void load(GameModel model) {
        model.getBoard().setCells(savedBoard);
        model.getScoreManager().setScore(savedScore);
        model.getMoveManager().setMoves(savedMoves);
        model.setSelectedPosition(null);
        model.setGameOver(savedMoves <= 0);
    }
}
