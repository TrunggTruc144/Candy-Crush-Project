public class MoveManager {
    private int moves;

    public MoveManager() {
        moves = 20;
    }

    public void decreaseMove() {
        if (moves > 0) {
            moves--;
        }
    }

    public void resetMoves() {
        moves = 20;
    }

    public int getMoves() {
        return moves;
    }

    public void setMoves(int moves) {
        this.moves = moves;
    }

    public boolean hasMovesLeft() {
        return moves > 0;
    }
}
