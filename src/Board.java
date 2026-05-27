import java.util.Random;

public class Board {
    public static final int SIZE = 8;
    public static final int EMPTY = -1;
    public static final int CANDY_TYPES = 6;

    private int[][] cells;
    private Random random;

    public Board() {
        cells = new int[SIZE][SIZE];
        random = new Random();
    }

    public void generateBoard() {
        for (int row = 0; row < SIZE; row++) {
            for (int col = 0; col < SIZE; col++) {
                cells[row][col] = randomCandy();
            }
        }
    }

    public int randomCandy() {
        return random.nextInt(CANDY_TYPES);
    }

    public int getCandy(int row, int col) {
        return cells[row][col];
    }

    public void setCandy(int row, int col, int candy) {
        cells[row][col] = candy;
    }

    public boolean isInside(int row, int col) {
        return row >= 0 && row < SIZE && col >= 0 && col < SIZE;
    }

    public int[][] copyCells() {
        int[][] copy = new int[SIZE][SIZE];
        for (int row = 0; row < SIZE; row++) {
            for (int col = 0; col < SIZE; col++) {
                copy[row][col] = cells[row][col];
            }
        }
        return copy;
    }

    public void setCells(int[][] newCells) {
        for (int row = 0; row < SIZE; row++) {
            for (int col = 0; col < SIZE; col++) {
                cells[row][col] = newCells[row][col];
            }
        }
    }
}
