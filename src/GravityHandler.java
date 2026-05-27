public class GravityHandler {
    public void applyGravity(Board board) {
        for (int col = 0; col < Board.SIZE; col++) {
            int emptyRow = Board.SIZE - 1;

            for (int row = Board.SIZE - 1; row >= 0; row--) {
                if (board.getCandy(row, col) != Board.EMPTY) {
                    board.setCandy(emptyRow, col, board.getCandy(row, col));

                    if (emptyRow != row) {
                        board.setCandy(row, col, Board.EMPTY);
                    }

                    emptyRow--;
                }
            }
        }
    }
}
