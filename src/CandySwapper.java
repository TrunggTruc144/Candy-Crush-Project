public class CandySwapper {
    public boolean isNeighbor(Position a, Position b) {
        int rowDistance = Math.abs(a.getRow() - b.getRow());
        int colDistance = Math.abs(a.getCol() - b.getCol());
        return rowDistance + colDistance == 1;
    }

    public void swap(Board board, Position a, Position b) {
        int temp = board.getCandy(a.getRow(), a.getCol());
        board.setCandy(a.getRow(), a.getCol(), board.getCandy(b.getRow(), b.getCol()));
        board.setCandy(b.getRow(), b.getCol(), temp);
    }
}
