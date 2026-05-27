import java.util.ArrayList;

public class MatchFinder {
    public ArrayList<Position> findMatches(Board board) {
        ArrayList<Position> matches = new ArrayList<Position>();
        checkHorizontal(board, matches);
        checkVertical(board, matches);
        return matches;
    }

    private void checkHorizontal(Board board, ArrayList<Position> matches) {
        for (int row = 0; row < Board.SIZE; row++) {
            int count = 1;

            for (int col = 1; col < Board.SIZE; col++) {
                int current = board.getCandy(row, col);
                int previous = board.getCandy(row, col - 1);

                if (current != Board.EMPTY && current == previous) {
                    count++;
                } else {
                    if (count >= 3) {
                        for (int k = 0; k < count; k++) {
                            addMatch(matches, row, col - 1 - k);
                        }
                    }
                    count = 1;
                }
            }

            if (count >= 3) {
                for (int k = 0; k < count; k++) {
                    addMatch(matches, row, Board.SIZE - 1 - k);
                }
            }
        }
    }

    private void checkVertical(Board board, ArrayList<Position> matches) {
        for (int col = 0; col < Board.SIZE; col++) {
            int count = 1;

            for (int row = 1; row < Board.SIZE; row++) {
                int current = board.getCandy(row, col);
                int previous = board.getCandy(row - 1, col);

                if (current != Board.EMPTY && current == previous) {
                    count++;
                } else {
                    if (count >= 3) {
                        for (int k = 0; k < count; k++) {
                            addMatch(matches, row - 1 - k, col);
                        }
                    }
                    count = 1;
                }
            }

            if (count >= 3) {
                for (int k = 0; k < count; k++) {
                    addMatch(matches, Board.SIZE - 1 - k, col);
                }
            }
        }
    }

    private void addMatch(ArrayList<Position> matches, int row, int col) {
        for (Position p : matches) {
            if (p.getRow() == row && p.getCol() == col) {
                return;
            }
        }
        matches.add(new Position(row, col));
    }
}
