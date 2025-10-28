package state;
import model.Player;

public class XWonState implements GameState {
    @Override
    public void next(GameContext context, Player lastMover, boolean hasWon, boolean isDraw) {
        // terminal state
    }

    @Override
    public boolean isGameOver() {
        return true;
    }

    @Override
    public String label() {
        return "X_WON";
    }
}
