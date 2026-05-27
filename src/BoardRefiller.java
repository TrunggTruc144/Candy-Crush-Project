public class BoardRefiller {
    public void refill(Board board) {
        for (int row = 0; row < Board.SIZE; row++) {
            for (int col = 0; col < Board.SIZE; col++) {
                if (board.getCandy(row, col) == Board.EMPTY) {
                    board.setCandy(row, col, board.randomCandy());
                }
            }
        }
    }
}
