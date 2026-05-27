import java.util.ArrayList;

public class GameLogic {
    private MatchFinder matchFinder;
    private CandySwapper candySwapper;
    private GravityHandler gravityHandler;
    private BoardRefiller boardRefiller;

    public GameLogic() {
        matchFinder = new MatchFinder();
        candySwapper = new CandySwapper();
        gravityHandler = new GravityHandler();
        boardRefiller = new BoardRefiller();
    }

    public void prepareNewGame(GameModel model) {
        model.resetGame();
        removeInitialMatches(model.getBoard());
    }

    private void removeInitialMatches(Board board) {
        ArrayList<Position> matches = matchFinder.findMatches(board);

        while (!matches.isEmpty()) {
            for (Position p : matches) {
                board.setCandy(p.getRow(), p.getCol(), board.randomCandy());
            }
            matches = matchFinder.findMatches(board);
        }
    }

    public boolean isNeighbor(Position a, Position b) {
        return candySwapper.isNeighbor(a, b);
    }

    public ArrayList<Position> processMove(GameModel model, Position a, Position b) {
        Board board = model.getBoard();
        candySwapper.swap(board, a, b);

        ArrayList<Position> matches = matchFinder.findMatches(board);

        if (matches.isEmpty()) {
            candySwapper.swap(board, a, b);
            return matches;
        }

        model.getMoveManager().decreaseMove();
        if (!model.getMoveManager().hasMovesLeft()) {
            model.setGameOver(true);
        }

        return matches;
    }

    public void removeMatches(GameModel model, ArrayList<Position> matches) {
        Board board = model.getBoard();

        for (Position p : matches) {
            board.setCandy(p.getRow(), p.getCol(), Board.EMPTY);
        }

        model.getScoreManager().addScore(matches.size());
    }

    public ArrayList<Position> processCascade(GameModel model) {
        gravityHandler.applyGravity(model.getBoard());
        boardRefiller.refill(model.getBoard());
        return matchFinder.findMatches(model.getBoard());
    }

    public ArrayList<Position> findMatches(GameModel model) {
        return matchFinder.findMatches(model.getBoard());
    }
}
