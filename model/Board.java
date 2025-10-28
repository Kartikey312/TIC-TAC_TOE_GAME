package model;
public class Board {
    private final int rows;
    private final int columns;
    private final Symbol[][] grid;
    private int filled; // to detect draw quickly

    public Board(int rows, int columns) {
        this.rows = rows;
        this.columns = columns;
        this.grid = new Symbol[rows][columns];
        this.filled = 0;

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < columns; c++) {
                grid[r][c] = Symbol.EMPTY;
            }
        }
    }

    public boolean isValidMove(Position pos) {
        return pos != null
            && pos.row >= 0 && pos.row < rows
            && pos.col >= 0 && pos.col < columns
            && grid[pos.row][pos.col] == Symbol.EMPTY;
    }

    public void makeMove(Position pos, Symbol symbol) {
        grid[pos.row][pos.col] = symbol;
        filled++;
    }

    public boolean isFull() {
        return filled == rows * columns;
    }

    /** Check if the given symbol has a 3-in-a-row on this board (3x3 assumed). */
    public boolean hasWin(Symbol s) {
        if (s == Symbol.EMPTY) return false;

        // rows
        for (int r = 0; r < rows; r++) {
            if (grid[r][0] == s && grid[r][1] == s && grid[r][2] == s) return true;
        }
        // columns
        for (int c = 0; c < columns; c++) {
            if (grid[0][c] == s && grid[1][c] == s && grid[2][c] == s) return true;
        }
        // diagonals
        if (grid[0][0] == s && grid[1][1] == s && grid[2][2] == s) return true;
        if (grid[0][2] == s && grid[1][1] == s && grid[2][0] == s) return true;

        return false;
    }

    public void printBoard() {
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < columns; c++) {
                Symbol symbol = grid[r][c];
                switch (symbol) {
                    case X -> System.out.print(" X ");
                    case O -> System.out.print(" O ");
                    default -> System.out.print(" . ");
                }
                if (c < columns - 1) System.out.print("|");
            }
            System.out.println();
            if (r < rows - 1) System.out.println("---+---+---");
        }
        System.out.println();
    }
}
