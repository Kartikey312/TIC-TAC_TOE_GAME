package strategy;
import java.util.Scanner;

import model.Board;
import model.Position;

public class HumanPlayerStrategy implements PlayerStrategy {
    private final Scanner scanner = new Scanner(System.in);
    private final String playerName;

    public HumanPlayerStrategy(String playerName) {
        this.playerName = playerName;
    }

    @Override
    public Position makeMove(Board board) {
        while (true) {
            System.out.printf("%s, enter your move (row [0-2] and column [0-2]): ", playerName);
            try {
                int row = scanner.nextInt();
                int col = scanner.nextInt();
                Position move = new Position(row, col);
                if (board.isValidMove(move)) {
                    return move;
                }
                System.out.println("Invalid move. Cell is either out of bounds or occupied. Try again.");
            } catch (Exception e) {
                System.out.println("Invalid input. Please enter two integers like: 1 2");
                scanner.nextLine(); // clear buffer
            }
        }
    }
}
