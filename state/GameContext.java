package state;
import model.Player;

public class GameContext {
    private GameState currentState;

    public GameContext() {
        currentState = new XTurnState(); // X starts
    }

    public void setState(GameState state) {
        this.currentState = state;
    }

    public void next(Player lastMover, boolean hasWon, boolean isDraw) {
        currentState.next(this, lastMover, hasWon, isDraw);
    }

    public boolean isGameOver() {
        return currentState.isGameOver();
    }

    public GameState getCurrentState() {
        return currentState;
    }
}
