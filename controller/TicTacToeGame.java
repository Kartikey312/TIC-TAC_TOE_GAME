// ...existing code...
package controller;

import model.Board;
import model.Player;
import model.Position;
import model.Symbol;
import state.GameContext;
import strategy.PlayerStrategy;

public class TicTacToeGame implements BoardGames {
    private final Board board;
    private final Player playerX;
    private final Player playerO;
    private Player currentPlayer;
    private final GameContext gameContext;

    public TicTacToeGame(PlayerStrategy xStrategy, PlayerStrategy oStrategy, int rows, int columns) {
        this.board = new Board(rows, columns);
        this.playerX = new Player(Symbol.X, xStrategy);
        this.playerO = new Player(Symbol.O, oStrategy);
        this.currentPlayer = playerX; // X starts by convention
        this.gameContext = new GameContext(); // starts at XTurnState
    }

    @Override
    public void play() {
        do {
            System.out.println("Turn: " + (currentPlayer.getSymbol() == Symbol.X ? "X" : "O"));
            board.printBoard();

            Position move = currentPlayer.getPlayerStrategy().makeMove(board);
            board.makeMove(move, currentPlayer.getSymbol());

            boolean hasWon = board.hasWin(currentPlayer.getSymbol());
            boolean isDraw = !hasWon && board.isFull();

            gameContext.next(currentPlayer, hasWon, isDraw);
            if (!gameContext.isGameOver()) switchPlayer();
        } while (!gameContext.isGameOver());

        board.printBoard();
        announceResult();
    }

    private void switchPlayer() {
        currentPlayer = (currentPlayer == playerX) ? playerO : playerX;
    }

    private void announceResult() {
        String state = gameContext.getCurrentState().label();
        switch (state) {
            case "X_WON" -> System.out.println("Player X wins!");
            case "O_WON" -> System.out.println("Player O wins!");
            case "DRAW"  -> System.out.println("It's a draw!");
            default      -> System.out.println("Game ended.");
        }
    }
}
// ...existing code...